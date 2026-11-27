package cl.duoc.veterinaria.repository;

import cl.duoc.veterinaria.model.Mascota;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MascotaRepository extends JpaRepository<Mascota, Long> {
    List<Mascota> findByClienteId(Long clienteId);
    List<Mascota> findByClienteEmail(String email);
}
