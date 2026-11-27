package cl.duoc.veterinaria.controller;

import cl.duoc.veterinaria.dto.FichaRequest;
import cl.duoc.veterinaria.model.FichaClinica;
import cl.duoc.veterinaria.repository.FichaClinicaRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/fichas")
@Tag(name = "Fichas Clínicas", description = "Historial clínico médico veterinario digital")
public class FichaClinicaController {

    private final FichaClinicaRepository fichaRepository;

    public FichaClinicaController(FichaClinicaRepository fichaRepository) {
        this.fichaRepository = fichaRepository;
    }

    @GetMapping
    @Operation(summary = "Listar todas las atenciones médicas registradas")
    public List<FichaClinica> listarTodas() {
        return fichaRepository.findAll();
    }

    @GetMapping("/mascota/{mascotaId}")
    @Operation(summary = "Historial clínico por ID de mascota")
    public List<FichaClinica> porMascota(@PathVariable Long mascotaId) {
        return fichaRepository.findByMascotaId(mascotaId);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener ficha clínica por ID")
    public ResponseEntity<FichaClinica> obtenerPorId(@PathVariable Long id) {
        return fichaRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Registrar nueva atención clínica / consulta médica")
    public ResponseEntity<FichaClinica> registrar(@Valid @RequestBody FichaRequest req) {
        var f = new FichaClinica();
        f.setMascotaId(req.mascotaId());
        f.setMascotaNombre(req.mascotaNombre());
        f.setVeterinario(req.veterinario());
        f.setMotivo(req.motivo());
        f.setDiagnostico(req.diagnostico());
        f.setTratamiento(req.tratamiento());

        var guardada = fichaRepository.save(f);
        return ResponseEntity.status(HttpStatus.CREATED).body(guardada);
    }
}
