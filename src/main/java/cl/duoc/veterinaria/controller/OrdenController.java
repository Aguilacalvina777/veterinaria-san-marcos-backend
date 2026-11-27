package cl.duoc.veterinaria.controller;

import cl.duoc.veterinaria.dto.OrdenRequest;
import cl.duoc.veterinaria.model.Orden;
import cl.duoc.veterinaria.model.OrdenItem;
import cl.duoc.veterinaria.repository.OrdenRepository;
import cl.duoc.veterinaria.repository.ProductoRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/ordenes")
@Tag(name = "Órdenes de Compra", description = "Ventas de farmacia y boletas electrónicas generadas")
public class OrdenController {

    private final OrdenRepository ordenRepository;
    private final ProductoRepository productoRepository;

    public OrdenController(OrdenRepository ordenRepository, ProductoRepository productoRepository) {
        this.ordenRepository = ordenRepository;
        this.productoRepository = productoRepository;
    }

    @GetMapping
    @Operation(summary = "Listar todas las órdenes de compra (ADMIN / RECEPCIONISTA)")
    public List<Orden> listarTodas() {
        return ordenRepository.findByOrderByFechaCreacionDesc();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener orden por ID")
    public ResponseEntity<Orden> obtenerPorId(@PathVariable Long id) {
        return ordenRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/codigo/{codigo}")
    @Operation(summary = "Buscar orden por código de boleta (ej: ORD20240705)")
    public ResponseEntity<Orden> obtenerPorCodigo(@PathVariable String codigo) {
        return ordenRepository.findByCodigoOrden(codigo)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @Transactional
    @Operation(summary = "Crear nueva orden desde el checkout (descuenta inventario de productos)")
    public ResponseEntity<Orden> crear(@Valid @RequestBody OrdenRequest req) {
        var orden = new Orden();
        orden.setCodigoOrden("ORD" + System.currentTimeMillis());
        orden.setClienteNombre(req.clienteNombre());
        orden.setClienteEmail(req.clienteEmail());
        orden.setDireccion(req.direccion());
        orden.setComuna(req.comuna());
        orden.setNotas(req.notas());
        orden.setTotal(req.total());
        orden.setMetodoPago(req.metodoPago() != null ? req.metodoPago() : "Webpay Plus");
        orden.setEstado("Aprobado");
        orden.setFechaCreacion(LocalDateTime.now());

        for (var itemReq : req.items()) {
            var item = new OrdenItem();
            item.setOrden(orden);
            item.setCodigo(itemReq.codigo());
            item.setNombre(itemReq.nombre());
            item.setPrecio(itemReq.precio());
            item.setCantidad(itemReq.cantidad());
            item.setSubtotal(itemReq.subtotal());
            orden.getItems().add(item);

            // Descontar inventario físico del producto
            productoRepository.findByCodigo(itemReq.codigo()).ifPresent(p -> {
                int nuevoStock = Math.max(0, p.getStock() - itemReq.cantidad());
                p.setStock(nuevoStock);
                productoRepository.save(p);
            });
        }

        var guardada = ordenRepository.save(orden);
        return ResponseEntity.status(HttpStatus.CREATED).body(guardada);
    }
}
