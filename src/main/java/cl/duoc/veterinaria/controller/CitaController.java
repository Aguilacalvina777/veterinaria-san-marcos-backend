package cl.duoc.veterinaria.controller;

import cl.duoc.veterinaria.dto.CitaRequest;
import cl.duoc.veterinaria.model.Cita;
import cl.duoc.veterinaria.repository.CitaRepository;
import cl.duoc.veterinaria.repository.UsuarioRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/citas")
@Tag(name = "Citas Médicas", description = "Gestión de agendamiento, confirmación y reprogramación de horas")
public class CitaController {

    private final CitaRepository citaRepository;
    private final UsuarioRepository usuarioRepository;

    public CitaController(CitaRepository citaRepository, UsuarioRepository usuarioRepository) {
        this.citaRepository = citaRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @GetMapping
    @Operation(summary = "Listar todas las citas (ADMIN / RECEPCIONISTA)")
    public List<Cita> listarTodas() {
        return citaRepository.findByOrderByFechaDescHoraDesc();
    }

    @GetMapping("/mis-citas")
    @Operation(summary = "Obtener citas del usuario autenticado (CLIENTE)")
    public List<Cita> misCitas(Authentication auth) {
        if (auth == null || !auth.isAuthenticated()) {
            return List.of();
        }
        var u = usuarioRepository.findByUsername(auth.getName()).orElse(null);
        if (u != null && u.getEmail() != null) {
            return citaRepository.findByTutorEmail(u.getEmail());
        }
        return citaRepository.findByTutorEmail(auth.getName());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener detalle de una cita por ID")
    public ResponseEntity<Cita> obtenerPorId(@PathVariable Long id) {
        return citaRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Solicitar nueva cita médica veterinaria")
    public ResponseEntity<Cita> solicitar(@Valid @RequestBody CitaRequest req, Authentication auth) {
        var c = new Cita();
        c.setFecha(req.fecha());
        c.setHora(req.hora());
        c.setMascotaNombre(req.mascotaNombre());
        c.setMascotaEspecie(req.mascotaEspecie() != null ? req.mascotaEspecie() : "Perro");
        c.setServicioCodigo(req.servicioCodigo());
        c.setServicioNombre(req.servicioNombre());
        c.setTutorNombre(req.tutorNombre());
        c.setTutorTelefono(req.tutorTelefono());

        // Si hay usuario autenticado y no envio email, usar el email de la cuenta
        if ((req.tutorEmail() == null || req.tutorEmail().isBlank()) && auth != null) {
            var u = usuarioRepository.findByUsername(auth.getName()).orElse(null);
            c.setTutorEmail(u != null ? u.getEmail() : auth.getName());
        } else {
            c.setTutorEmail(req.tutorEmail());
        }

        c.setNotas(req.notas());
        c.setEstado(Cita.EstadoCita.PENDIENTE);

        var guardada = citaRepository.save(c);
        return ResponseEntity.status(HttpStatus.CREATED).body(guardada);
    }

    @PutMapping("/{id}/estado")
    @Operation(summary = "Cambiar estado de una cita (CONFIRMADA, REAGENDADA, COMPLETADA, CANCELADA)")
    public ResponseEntity<Cita> cambiarEstado(@PathVariable Long id, @RequestBody Map<String, String> body) {
        String nuevoEstadoStr = body.get("estado");
        if (nuevoEstadoStr == null) {
            return ResponseEntity.badRequest().build();
        }

        try {
            Cita.EstadoCita nuevoEstado = Cita.EstadoCita.valueOf(nuevoEstadoStr.toUpperCase());
            return citaRepository.findById(id).map(c -> {
                c.setEstado(nuevoEstado);
                if (body.containsKey("fecha")) c.setFecha(body.get("fecha"));
                if (body.containsKey("hora")) c.setHora(body.get("hora"));
                if (body.containsKey("notas")) c.setNotas(body.get("notas"));
                return ResponseEntity.ok(citaRepository.save(c));
            }).orElse(ResponseEntity.notFound().build());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar cita (ADMIN / RECEPCIONISTA)")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (!citaRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        citaRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
