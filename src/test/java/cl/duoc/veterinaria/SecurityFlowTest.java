package cl.duoc.veterinaria;

import cl.duoc.veterinaria.controller.MascotaController;
import cl.duoc.veterinaria.controller.ProductoController;
import cl.duoc.veterinaria.controller.ServicioController;
import cl.duoc.veterinaria.controller.UsuarioController;
import cl.duoc.veterinaria.model.Usuario;
import cl.duoc.veterinaria.repository.ClienteRepository;
import cl.duoc.veterinaria.repository.MascotaRepository;
import cl.duoc.veterinaria.repository.ProductoRepository;
import cl.duoc.veterinaria.repository.ServicioRepository;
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
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;
import java.util.Optional;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = {
        ServicioController.class,
        ProductoController.class,
        MascotaController.class,
        UsuarioController.class
})
@Import({SecurityConfig.class, JwtFilter.class})
class SecurityFlowTest {

    @Autowired
    private MockMvc mvc;

    @MockBean
    private JwtService jwt;

    @MockBean
    private UsuarioRepository usuarios;

    @MockBean
    private ServicioRepository servicios;

    @MockBean
    private ProductoRepository productos;

    @MockBean
    private MascotaRepository mascotas;

    @MockBean
    private ClienteRepository clientes;

    private void mockUsuario(String token, String username, Usuario.Rol rol) {
        Usuario u = new Usuario();
        u.setUsername(username);
        u.setRol(rol);
        u.setNombre("Test " + username);
        u.setEmail(username + "@sanmarcos.cl");
        when(jwt.usuario(token)).thenReturn(username);
        when(usuarios.findByUsername(username)).thenReturn(Optional.of(u));
    }

    @Test
    @DisplayName("Catalogo de servicios es publico sin token (200 OK)")
    void serviciosPublicosSinToken() throws Exception {
        when(servicios.findAll()).thenReturn(Collections.emptyList());
        mvc.perform(get("/api/servicios"))
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("Catalogo de farmacia y productos es publico sin token (200 OK)")
    void productosPublicosSinToken() throws Exception {
        when(productos.findAll()).thenReturn(Collections.emptyList());
        mvc.perform(get("/api/productos"))
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("Crear mascota sin token es rechazado con 401 Unauthorized")
    void postMascotaSinTokenEs401() throws Exception {
        String json = "{\"nombre\":\"Rocky\",\"especie\":\"Perro\",\"raza\":\"Labrador\",\"edad\":3}";
        mvc.perform(post("/api/mascotas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isUnauthorized());
    }

    @Test
    @DisplayName("Cliente autenticado no puede acceder a administracion de usuarios (403 Forbidden)")
    void clienteAccesoAdminUsuariosEs403() throws Exception {
        mockUsuario("token-cliente", "cliente", Usuario.Rol.CLIENTE);
        mvc.perform(get("/api/usuarios").header("Authorization", "Bearer token-cliente"))
                .andExpect(status().isForbidden());
    }

    @Test
    @DisplayName("Administrador autenticado puede acceder a la gestion de usuarios (200 OK)")
    void adminAccesoAdminUsuariosEs200() throws Exception {
        mockUsuario("token-admin", "admin", Usuario.Rol.ADMIN);
        when(usuarios.findAll()).thenReturn(Collections.emptyList());
        mvc.perform(get("/api/usuarios").header("Authorization", "Bearer token-admin"))
                .andExpect(status().isOk());
    }
}
