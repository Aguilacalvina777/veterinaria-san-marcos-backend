package cl.duoc.veterinaria.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "productos")
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(unique = true, nullable = false, length = 20)
    private String codigo; // ME001, ME002...

    @NotBlank
    @Column(nullable = false, length = 50)
    private String categoria; // Antibióticos, Antiparasitarios, etc.

    @NotBlank
    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(length = 100)
    private String principioActivo;

    @Column(length = 50)
    private String presentacion;

    @Column(length = 50)
    private String especie;

    @NotNull
    @Column(nullable = false)
    private Integer stock = 0;

    @NotNull
    @Column(nullable = false)
    private Integer criticalStock = 15;

    @NotNull
    @Column(nullable = false)
    private Integer precio;

    private Integer offerPrice;

    @Column(length = 500)
    private String image;

    @Column(length = 500)
    private String description;

    public Producto() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getPrincipioActivo() { return principioActivo; }
    public void setPrincipioActivo(String principioActivo) { this.principioActivo = principioActivo; }

    public String getPresentacion() { return presentacion; }
    public void setPresentacion(String presentacion) { this.presentacion = presentacion; }

    public String getEspecie() { return especie; }
    public void setEspecie(String especie) { this.especie = especie; }

    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }

    public Integer getCriticalStock() { return criticalStock; }
    public void setCriticalStock(Integer criticalStock) { this.criticalStock = criticalStock; }

    public Integer getPrecio() { return precio; }
    public void setPrecio(Integer precio) { this.precio = precio; }

    public Integer getOfferPrice() { return offerPrice; }
    public void setOfferPrice(Integer offerPrice) { this.offerPrice = offerPrice; }

    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
