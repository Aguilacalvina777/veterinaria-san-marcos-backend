package cl.duoc.veterinaria.repository;

import cl.duoc.veterinaria.model.Orden;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.List;

public interface OrdenRepository extends JpaRepository<Orden, Long> {
    Optional<Orden> findByCodigoOrden(String codigoOrden);
    List<Orden> findByClienteEmail(String clienteEmail);
    List<Orden> findByOrderByFechaCreacionDesc();
}
