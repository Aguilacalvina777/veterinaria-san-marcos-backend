package cl.duoc.veterinaria;

import cl.duoc.veterinaria.controller.AuthController;
import cl.duoc.veterinaria.model.Usuario;
import cl.duoc.veterinaria.repository.ClienteRepository;
import cl.duoc.veterinaria.repository.UsuarioRepository;
import cl.duoc.veterinaria.security.JwtFilter;
import cl.duoc.veterinaria.security.JwtService;
import cl.duoc.veterinaria.security.SecurityConfig;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Optional;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = AuthController.class)
@Import({SecurityConfig.class, JwtFilter.class})
class AuthMeSecurityTest {

    @Autowired
    private MockMvc mvc;

    @MockBean
    private JwtService jwt;

    @MockBean
    private UsuarioRepository usuarios;

    @MockBean
    private ClienteRepository clientes;

    @MockBean
    private PasswordEncoder passwordEncoder;

    @Test
    @DisplayName("GET /auth/me sin cabecera Authorization responde 401 Unauthorized")
    void sinTokenMeEs401() throws Exception {
        mvc.perform(get("/auth/me"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    @DisplayName("GET /auth/me con token valido de CLIENTE retorna datos y rol")
    void clienteTokenMeDevuelveRolActual() throws Exception {
        Usuario u = new Usuario();
        u.setUsername("cliente");
        u.setNombre("Cliente Prueba");
        u.setEmail("cliente@sanmarcos.cl");
        u.setRol(Usuario.Rol.CLIENTE);

        when(jwt.usuario("token-cliente")).thenReturn("cliente");
        when(usuarios.findByUsername("cliente")).thenReturn(Optional.of(u));

        mvc.perform(get("/auth/me").header("Authorization", "Bearer token-cliente"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.username").value("cliente"))
                .andExpect(jsonPath("$.nombre").value("Cliente Prueba"))
                .andExpect(jsonPath("$.rol").value("CLIENTE"));
    }

    @Test
    @DisplayName("GET /auth/me con token valido de ADMIN retorna rol ADMIN")
    void adminTokenMeDevuelveRolAdmin() throws Exception {
        Usuario admin = new Usuario();
        admin.setUsername("admin");
        admin.setNombre("Administrador San Marcos");
        admin.setEmail("admin@sanmarcos.cl");
        admin.setRol(Usuario.Rol.ADMIN);

        when(jwt.usuario("token-admin")).thenReturn("admin");
        when(usuarios.findByUsername("admin")).thenReturn(Optional.of(admin));

        mvc.perform(get("/auth/me").header("Authorization", "Bearer token-admin"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.username").value("admin"))
                .andExpect(jsonPath("$.rol").value("ADMIN"));
    }
}
