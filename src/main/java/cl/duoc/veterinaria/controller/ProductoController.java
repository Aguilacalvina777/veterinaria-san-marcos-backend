package cl.duoc.veterinaria.controller;

import cl.duoc.veterinaria.model.Producto;
import cl.duoc.veterinaria.repository.ProductoRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
@Tag(name = "Productos y Farmacia", description = "Inventario de medicamentos, vacunas y artículos farmacéuticos")
public class ProductoController {

    private final ProductoRepository productoRepository;

    public ProductoController(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    @GetMapping
    @Operation(summary = "Listar todos los productos y medicamentos en stock")
    public List<Producto> listarTodos() {
        return productoRepository.findAll();
    }

    @GetMapping("/criticos")
    @Operation(summary = "Listado de productos con stock crítico (alerta de reposición)")
    public List<Producto> listarCriticos() {
        return productoRepository.findStockCritico();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener producto por ID")
    public ResponseEntity<Producto> obtenerPorId(@PathVariable Long id) {
        return productoRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/codigo/{codigo}")
    @Operation(summary = "Buscar producto por código (ej: ME001)")
    public ResponseEntity<Producto> obtenerPorCodigo(@PathVariable String codigo) {
        return productoRepository.findByCodigo(codigo)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Crear nuevo medicamento o insumo (ADMIN)")
    public ResponseEntity<Producto> crear(@Valid @RequestBody Producto producto) {
        if (productoRepository.findByCodigo(producto.getCodigo()).isPresent()) {
            return ResponseEntity.badRequest().build();
        }
        var guardado = productoRepository.save(producto);
        return ResponseEntity.status(HttpStatus.CREATED).body(guardado);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar medicamento/stock (ADMIN)")
    public ResponseEntity<Producto> actualizar(@PathVariable Long id, @Valid @RequestBody Producto nuevo) {
        return productoRepository.findById(id).map(p -> {
            p.setNombre(nuevo.getNombre());
            p.setCategoria(nuevo.getCategoria());
            p.setPrincipioActivo(nuevo.getPrincipioActivo());
            p.setPresentacion(nuevo.getPresentacion());
            p.setEspecie(nuevo.getEspecie());
            p.setStock(nuevo.getStock());
            p.setCriticalStock(nuevo.getCriticalStock());
            p.setPrecio(nuevo.getPrecio());
            p.setOfferPrice(nuevo.getOfferPrice());
            p.setDescription(nuevo.getDescription());
            p.setImage(nuevo.getImage());
            return ResponseEntity.ok(productoRepository.save(p));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar producto del inventario (ADMIN)")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (!productoRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        productoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
