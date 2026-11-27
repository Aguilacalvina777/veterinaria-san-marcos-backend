package cl.duoc.veterinaria.repository;

import cl.duoc.veterinaria.model.FichaClinica;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FichaClinicaRepository extends JpaRepository<FichaClinica, Long> {
    List<FichaClinica> findByMascotaId(Long mascotaId);
    List<FichaClinica> findByMascotaNombreIgnoreCase(String mascotaNombre);
}
