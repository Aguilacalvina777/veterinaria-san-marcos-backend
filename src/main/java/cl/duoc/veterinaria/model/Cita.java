package cl.duoc.veterinaria.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDate;

@Entity
@Table(name = "citas")
public class Cita {

    public enum EstadoCita {
        PENDIENTE,
        CONFIRMADA,
        REAGENDADA,
        COMPLETADA,
        CANCELADA
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false, length = 20)
    private String fecha; // YYYY-MM-DD

    @NotBlank
    @Column(nullable = false, length = 10)
    private String hora; // HH:mm

    @NotBlank
    @Column(nullable = false, length = 50)
    private String mascotaNombre;

    @Column(length = 30)
    private String mascotaEspecie;

    @Column(length = 20)
    private String servicioCodigo;

    @NotBlank
    @Column(nullable = false, length = 100)
    private String servicioNombre;

    @NotBlank
    @Column(nullable = false, length = 100)
    private String tutorNombre;

    @Column(length = 20)
    private String tutorTelefono;

    @Column(length = 100)
    private String tutorEmail;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private EstadoCita estado = EstadoCita.PENDIENTE;

    @Column(length = 500)
    private String notas;

    @Column(length = 20)
    private String fechaCreacion;

    public Cita() {
        this.fechaCreacion = LocalDate.now().toString();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }

    public String getHora() { return hora; }
    public void setHora(String hora) { this.hora = hora; }

    public String getMascotaNombre() { return mascotaNombre; }
    public void setMascotaNombre(String mascotaNombre) { this.mascotaNombre = mascotaNombre; }

    public String getMascotaEspecie() { return mascotaEspecie; }
    public void setMascotaEspecie(String mascotaEspecie) { this.mascotaEspecie = mascotaEspecie; }

    public String getServicioCodigo() { return servicioCodigo; }
    public void setServicioCodigo(String servicioCodigo) { this.servicioCodigo = servicioCodigo; }

    public String getServicioNombre() { return servicioNombre; }
    public void setServicioNombre(String servicioNombre) { this.servicioNombre = servicioNombre; }

    public String getTutorNombre() { return tutorNombre; }
    public void setTutorNombre(String tutorNombre) { this.tutorNombre = tutorNombre; }

    public String getTutorTelefono() { return tutorTelefono; }
    public void setTutorTelefono(String tutorTelefono) { this.tutorTelefono = tutorTelefono; }

    public String getTutorEmail() { return tutorEmail; }
    public void setTutorEmail(String tutorEmail) { this.tutorEmail = tutorEmail; }

    public EstadoCita getEstado() { return estado; }
    public void setEstado(EstadoCita estado) { this.estado = estado; }

    public String getNotas() { return notas; }
    public void setNotas(String notas) { this.notas = notas; }

    public String getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(String fechaCreacion) { this.fechaCreacion = fechaCreacion; }
}
