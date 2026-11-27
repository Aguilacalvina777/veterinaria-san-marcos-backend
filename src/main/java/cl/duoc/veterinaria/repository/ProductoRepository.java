package cl.duoc.veterinaria.repository;

import cl.duoc.veterinaria.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;
import java.util.Optional;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
    Optional<Producto> findByCodigo(String codigo);
    List<Producto> findByCategoria(String categoria);

    @Query("SELECT p FROM Producto p WHERE p.stock <= p.criticalStock")
    List<Producto> findStockCritico();
}
