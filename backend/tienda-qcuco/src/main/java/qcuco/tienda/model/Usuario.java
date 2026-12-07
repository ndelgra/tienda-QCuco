package qcuco.tienda.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import qcuco.tienda.model.enums.Rol;

import java.time.LocalDate;

/*
* Representa a un usuario registrado en la tienda.
* Almacena sus datos personales, dirección de envío, rol...
*
* Usamos las anotaciones necesarias para crear una entidad y así JPA pueda manejar
 los datos relacionalez usando objetos.

 También añadimos anotaciones de Lombok para reducir las líneas de código, resultado
 más claro pero igual de completo.

 Basado en soluciones a ejercicios propuestas por el profesor
* */

@Entity
@Table(name="usuario")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El uid es obligatorio")
    @Column(nullable = false, unique = true, length = 150)
    private String uid;

    @NotBlank(message = "El email es obligatorio")
    @Column(nullable = false, unique = true, length = 150)
    private String email;

    @NotBlank(message = "EL nombre es obligatorio")
    @Column(nullable = false, length = 100)
    private String nombre;

    @NotBlank(message = "Los apellidos son obligatorios")
    @Column(nullable = false, length = 200)
    private String apellidos;

    @NotBlank(message = "La dirección de envío es obligatoria")
    @Column(nullable = false)
    private String direccionEnvio;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Rol rol;

    @NotNull(message = "La fecha de alta es obligatoria")
    @PastOrPresent(message = "La fecha de a no puede ser futura")
    @Column(nullable = false)
    private LocalDate fechaAlta;

}
