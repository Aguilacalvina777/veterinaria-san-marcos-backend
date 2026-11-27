package cl.duoc.veterinaria.controller;

import cl.duoc.veterinaria.dto.MascotaRequest;
import cl.duoc.veterinaria.model.Mascota;
import cl.duoc.veterinaria.repository.ClienteRepository;
import cl.duoc.veterinaria.repository.MascotaRepository;
import cl.duoc.veterinaria.repository.UsuarioRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/mascotas")
@Tag(name = "Pacientes / Mascotas", description = "CRUD de pacientes atendidos en la clínica")
public class MascotaController {

    private final MascotaRepository mascotaRepository;
    private final ClienteRepository clienteRepository;
    private final UsuarioRepository usuarioRepository;

    public MascotaController(
            MascotaRepository mascotaRepository,
            ClienteRepository clienteRepository,
            UsuarioRepository usuarioRepository) {
        this.mascotaRepository = mascotaRepository;
        this.clienteRepository = clienteRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @GetMapping
    @Operation(summary = "Listar todas las mascotas")
    public List<Mascota> listarTodas() {
        return mascotaRepository.findAll();
    }

    @GetMapping("/mis-mascotas")
    @Operation(summary = "Listar mascotas del cliente conectado")
    public List<Mascota> misMascotas(Authentication auth) {
        if (auth == null || !auth.isAuthenticated()) {
            return List.of();
        }
        var u = usuarioRepository.findByUsername(auth.getName()).orElse(null);
        if (u != null && u.getEmail() != null) {
            return mascotaRepository.findByClienteEmail(u.getEmail());
        }
        return mascotaRepository.findByClienteEmail(auth.getName());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener mascota por ID")
    public ResponseEntity<Mascota> obtenerPorId(@PathVariable Long id) {
        return mascotaRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Registrar nueva mascota")
    public ResponseEntity<Mascota> crear(@Valid @RequestBody MascotaRequest req) {
        var m = new Mascota();
        m.setNombre(req.nombre());
        m.setEspecie(req.especie());
        m.setRaza(req.raza());
        m.setEdad(req.edad());
        m.setSexo(req.sexo());
        m.setPeso(req.peso());
        m.setChipNumero(req.chipNumero());

        if (req.clienteId() != null) {
            clienteRepository.findById(req.clienteId()).ifPresent(m::setCliente);
        }

        var guardada = mascotaRepository.save(m);
        return ResponseEntity.status(HttpStatus.CREATED).body(guardada);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar datos de una mascota")
    public ResponseEntity<Mascota> actualizar(@PathVariable Long id, @Valid @RequestBody MascotaRequest req) {
        return mascotaRepository.findById(id).map(m -> {
            m.setNombre(req.nombre());
            m.setEspecie(req.especie());
            m.setRaza(req.raza());
            m.setEdad(req.edad());
            m.setSexo(req.sexo());
            m.setPeso(req.peso());
            m.setChipNumero(req.chipNumero());
            if (req.clienteId() != null) {
                clienteRepository.findById(req.clienteId()).ifPresent(m::setCliente);
            }
            return ResponseEntity.ok(mascotaRepository.save(m));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar mascota (ADMIN)")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (!mascotaRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        mascotaRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
