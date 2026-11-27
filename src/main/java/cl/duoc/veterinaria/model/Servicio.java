package cl.duoc.veterinaria.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "servicios")
public class Servicio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(unique = true, nullable = false, length = 20)
    private String codigo; // SV001, VA001, CI001, etc.

    @NotBlank
    @Column(nullable = false, length = 50)
    private String categoria; // Consultas, Vacunación, Cirugía, etc.

    @NotBlank
    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(length = 50)
    private String especie; // Perro / Gato, Ave / Conejo, Todas

    @Column(length = 30)
    private String duracion; // 30 min, 60 min

    @NotNull
    @Column(nullable = false)
    private Integer precio; // en CLP

    @Column(length = 255)
    private String observaciones;

    public Servicio() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEspecie() { return especie; }
    public void setEspecie(String especie) { this.especie = especie; }

    public String getDuracion() { return duracion; }
    public void setDuracion(String duracion) { this.duracion = duracion; }

    public Integer getPrecio() { return precio; }
    public void setPrecio(Integer precio) { this.precio = precio; }

    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }
}
