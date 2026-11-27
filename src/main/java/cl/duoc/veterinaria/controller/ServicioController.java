package cl.duoc.veterinaria.controller;

import cl.duoc.veterinaria.model.Servicio;
import cl.duoc.veterinaria.repository.ServicioRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/servicios")
@Tag(name = "Servicios Clínicos", description = "Catálogo de prestaciones veterinarias de Veterinaria San Marcos")
public class ServicioController {

    private final ServicioRepository servicioRepository;

    public ServicioController(ServicioRepository servicioRepository) {
        this.servicioRepository = servicioRepository;
    }

    @GetMapping
    @Operation(summary = "Listar todos los servicios clínicos")
    public List<Servicio> listarTodos() {
        return servicioRepository.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener servicio clínico por ID")
    public ResponseEntity<Servicio> obtenerPorId(@PathVariable Long id) {
        return servicioRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/codigo/{codigo}")
    @Operation(summary = "Buscar servicio por código (ej: SV001, VA001)")
    public ResponseEntity<Servicio> obtenerPorCodigo(@PathVariable String codigo) {
        return servicioRepository.findByCodigo(codigo)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Crear nuevo servicio (ADMIN)")
    public ResponseEntity<Servicio> crear(@Valid @RequestBody Servicio servicio) {
        if (servicioRepository.findByCodigo(servicio.getCodigo()).isPresent()) {
            return ResponseEntity.badRequest().build();
        }
        var guardado = servicioRepository.save(servicio);
        return ResponseEntity.status(HttpStatus.CREATED).body(guardado);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar servicio existente (ADMIN)")
    public ResponseEntity<Servicio> actualizar(@PathVariable Long id, @Valid @RequestBody Servicio nuevo) {
        return servicioRepository.findById(id).map(s -> {
            s.setNombre(nuevo.getNombre());
            s.setCategoria(nuevo.getCategoria());
            s.setEspecie(nuevo.getEspecie());
            s.setDuracion(nuevo.getDuracion());
            s.setPrecio(nuevo.getPrecio());
            s.setObservaciones(nuevo.getObservaciones());
            return ResponseEntity.ok(servicioRepository.save(s));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar servicio (ADMIN)")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (!servicioRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        servicioRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
