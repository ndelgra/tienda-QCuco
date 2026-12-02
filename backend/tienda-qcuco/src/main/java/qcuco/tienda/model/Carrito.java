package qcuco.tienda.model;

import java.util.ArrayList;
import java.util.List;

/*
* Representa el carrito de compra de un usuario.
* Contiene los productos que el usuario quiere comprar.
* */

public class Carrito {
    private Long id;
    private Usuario usuario;
    private List<LineaCarrito> lineas = new ArrayList<LineaCarrito>();

    // Constructor con todos los atributos
    public Carrito(Long id, Usuario usuario, List<LineaCarrito> lineas) {
        this.id = id;
        this.usuario = usuario;
        this.lineas = lineas;
    }

    // Getters y setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public List<LineaCarrito> getLineas() {
        return lineas;
    }

    public void setLineas(List<LineaCarrito> lineas) {
        this.lineas = lineas;
    }
}
