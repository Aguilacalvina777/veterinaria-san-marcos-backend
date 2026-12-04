package cl.duoc.veterinaria.controller;

import cl.duoc.veterinaria.dto.AuthDtos.*;
import cl.duoc.veterinaria.model.Cliente;
import cl.duoc.veterinaria.model.Usuario;
import cl.duoc.veterinaria.repository.ClienteRepository;
import cl.duoc.veterinaria.repository.UsuarioRepository;
import cl.duoc.veterinaria.security.JwtService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
@Tag(name = "Autenticación", description = "Endpoints de inicio de sesión, registro y verificación JWT")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final UsuarioRepository usuarioRepository;
    private final ClienteRepository clienteRepository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;

    public AuthController(
            AuthenticationManager authenticationManager,
            UsuarioRepository usuarioRepository,
            ClienteRepository clienteRepository,
            JwtService jwtService,
            PasswordEncoder passwordEncoder) {
        this.authenticationManager = authenticationManager;
        this.usuarioRepository = usuarioRepository;
        this.clienteRepository = clienteRepository;
        this.jwtService = jwtService;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/login")
    @Operation(summary = "Inicio de sesión", description = "Genera un token JWT para autenticar solicitudes posteriores")
    public ResponseEntity<TokenResponse> login(@Valid @RequestBody LoginRequest req) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(req.username(), req.password())
        );

        var usuario = usuarioRepository.findByUsername(req.username())
                .or(() -> usuarioRepository.findByEmail(req.username()))
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));

        String token = jwtService.crear(usuario);

        return ResponseEntity.ok(new TokenResponse(
                token,
                usuario.getUsername(),
                usuario.getRol().name(),
                usuario.getNombre(),
                "Bearer"
        ));
    }

    @GetMapping("/me")
    @Operation(summary = "Verificar sesión actual", description = "Retorna los datos del usuario autenticado vía JWT")
    public ResponseEntity<UserInfoResponse> me(Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return ResponseEntity.status(401).build();
        }

        var usuario = usuarioRepository.findByUsername(authentication.getName())
                .or(() -> usuarioRepository.findByEmail(authentication.getName()))
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));

        return ResponseEntity.ok(new UserInfoResponse(
                usuario.getUsername(),
                usuario.getRol().name(),
                usuario.getNombre(),
                usuario.getEmail()
        ));
    }

    @PostMapping("/register")
    @Operation(summary = "Registro público de tutores", description = "Crea una nueva cuenta de cliente con rol CLIENTE")
    public ResponseEntity<Map<String, Object>> register(@Valid @RequestBody RegisterRequest req) {
        if (usuarioRepository.existsByUsername(req.username())) {
            return ResponseEntity.badRequest().body(Map.of("error", "El nombre de usuario ya está registrado"));
        }
        if (req.email() != null && usuarioRepository.existsByEmail(req.email())) {
            return ResponseEntity.badRequest().body(Map.of("error", "El correo electrónico ya está registrado"));
        }

        var u = new Usuario();
        u.setUsername(req.username());
        u.setPassword(passwordEncoder.encode(req.password()));
        u.setNombre(req.nombre());
        u.setEmail(req.email());
        u.setTelefono(req.telefono());
        u.setRut(req.rut());
        u.setRol(Usuario.Rol.CLIENTE);
        u.setActivo(true);
        usuarioRepository.save(u);

        // Crear o asociar cliente
        var c = new Cliente();
        c.setNombre(req.nombre());
        c.setEmail(req.email());
        c.setTelefono(req.telefono());
        c.setRut(req.rut());
        clienteRepository.save(c);

        String token = jwtService.crear(u);

        return ResponseEntity.ok(Map.of(
                "mensaje", "Registro exitoso",
                "token", token,
                "username", u.getUsername(),
                "rol", u.getRol().name()
        ));
    }
}
