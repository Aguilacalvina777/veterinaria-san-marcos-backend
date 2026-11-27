package cl.duoc.veterinaria.repository;

import cl.duoc.veterinaria.model.Cita;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CitaRepository extends JpaRepository<Cita, Long> {
    List<Cita> findByTutorEmail(String tutorEmail);
    List<Cita> findByEstado(Cita.EstadoCita estado);
    List<Cita> findByOrderByFechaDescHoraDesc();
}
