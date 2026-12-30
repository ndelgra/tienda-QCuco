package qcuco.tienda.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

/*
* Representa una linea de un pedido.
* Guarda el producto, nombre, precio, cantidad y subtotal en el momento de la compra.
* */

@Entity
@Table(name = "lineas_pedido")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LineaPedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Producto añadido en el pedido
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "producto_id",  nullable = false)
    private Producto producto;

    @Column(nullable = false, length = 150)
    private String nombreProducto;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal precioUnitario;

    @Column(nullable = false)
    private Integer cantidad;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal subtotal;

    // Pedido al que pertenece la linea
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pedido_id", nullable = false)
    private Pedido pedido;

    // Constructor para crear una linea pedido
    public LineaPedido(Producto producto, String nombreProducto, BigDecimal precioUnitario, Integer cantidad, BigDecimal subtotal) {
        this.producto = producto;
        this.nombreProducto = nombreProducto;
        this.precioUnitario = precioUnitario;
        this.cantidad = cantidad;
        this.subtotal = subtotal;
    }
}
