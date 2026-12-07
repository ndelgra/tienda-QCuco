package qcuco.tienda.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/*
* Representa una categoría de los productos de la tienda.
* Contiene su identificador, nombre y descripción.
*
* Usamos las anotaciones necesarias para crear una entidad y así JPA pueda manejar
* los datos relacionalez usando objetos.
*
* También añadimos anotaciones de Lombok para reducir las líneas de código, resultado
* más claro pero igual de completo.
*
* El ID se genera automáticamente(@Id siempre es unica), para el resto de columnas tenemos en cuenta si el campo
* puede estar vacío, si debe ser único y su longitud máxima. También se contemplan mensajes para cadenas vacías.
*
* Basado en soluciones a ejercicios propuestas por el profesor
* */

@Entity
@Table(name="categoria")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    @Column(nullable = false, unique = true, length = 50)
    private String nombre;

    @Column(length = 300)
    private String descripcion;

}
