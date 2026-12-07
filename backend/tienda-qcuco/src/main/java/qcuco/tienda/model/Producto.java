package qcuco.tienda.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import qcuco.tienda.model.enums.Sexo;

import java.math.BigDecimal;
import java.time.LocalDate;

/*
* Representa un producto disponible en la tienda.
* Contiene su información, precio, stock y características.
*
*  Usamos las anotaciones necesarias para crear una entidad y así JPA pueda manejar
 * los datos relacionalez usando objetos.
 *
 * También añadimos anotaciones de Lombok para reducir las líneas de código, resultado
 * más claro pero igual de completo.
 *
 * El ID se genera automáticamente(@Id siempre es unica), para el resto de columnas tenemos en cuenta si el campo
 * puede estar vacío, si debe ser único, su longitud máxima, la precisión, la escala, la clave foránea, los enums...
*
* Basado en soluciones a ejercicios propuestas por el profesor
* */

@Entity
@Table(name="producto")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Hay que indicar el sku")
    @Column(nullable = false, unique = true, length = 50)
    private String sku;

    @NotBlank(message = "El nombre es obligatorio")
    @Column(nullable = false, length = 200)
    private String nombre;

    @Column(length = 1000)
    private String descripcion;

    @NotNull(message = "El precio es obligatorio")
    @Positive(message = "El precio debe ser positivo")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal precio;

    @NotNull(message = "El stock es obligatorio")
    @Min(value = 0, message = "El stock no puede ser negativo")
    @Column(nullable = false)
    private Integer stock;

    @Column(length = 1000)
    private String imagenUrl;

    @NotNull(message = "Hay que indicar si es destacado")
    @Column(nullable = false)
    private Boolean destacado;

    @NotNull(message = "La fecha de alta es obligatoria")
    @PastOrPresent(message = "La fecha de a no puede ser futura")
    @Column(nullable = false)
    private LocalDate fechaAlta;

    @ManyToOne
    @JoinColumn(name = "categoria_id", nullable = false)
    private Categoria categoria;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private Sexo sexo;

    @NotNull(message = "Hay que indicar si está activo")
    @Column(nullable = false)
    private Boolean activo;

    @NotBlank(message = "Hay que indicar la talla")
    @Column(nullable = false, length = 20)
    private String talla;

    @NotBlank(message = "Hay que indicar el color")
    @Column(nullable = false, length = 50)
    private String color;

}
