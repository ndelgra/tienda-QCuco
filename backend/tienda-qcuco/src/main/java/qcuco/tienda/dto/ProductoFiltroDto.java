package qcuco.tienda.dto;

import qcuco.tienda.model.enums.DireccionOrden;
import qcuco.tienda.model.enums.OrdenProducto;
import qcuco.tienda.model.enums.Sexo;

import java.math.BigDecimal;

public class ProductoFiltroDto {
    private Long categoriaId;
    private String q;
    private BigDecimal precioMin;
    private BigDecimal precioMax;
    private Boolean soloDisponibles;
    private Sexo sexo;
    private OrdenProducto orden;
    private DireccionOrden direccion;

    public ProductoFiltroDto() {
    }

    public Long getCategoriaId() {
        return categoriaId;
    }

    public void setCategoriaId(Long categoriaId) {
        this.categoriaId = categoriaId;
    }

    public String getQ() {
        return q;
    }

    public void setQ(String q) {
        this.q = q;
    }

    public BigDecimal getPrecioMin() {
        return precioMin;
    }

    public void setPrecioMin(BigDecimal precioMin) {
        this.precioMin = precioMin;
    }

    public BigDecimal getPrecioMax() {
        return precioMax;
    }

    public void setPrecioMax(BigDecimal precioMax) {
        this.precioMax = precioMax;
    }

    public Boolean getSoloDisponibles() {
        return soloDisponibles;
    }

    public void setSoloDisponibles(Boolean soloDisponibles) {
        this.soloDisponibles = soloDisponibles;
    }

    public Sexo getSexo() {
        return sexo;
    }

    public void setSexo(Sexo sexo) {
        this.sexo = sexo;
    }

    public OrdenProducto getOrden() {
        return orden;
    }

    public void setOrden(OrdenProducto orden) {
        this.orden = orden;
    }

    public DireccionOrden getDireccion() {
        return direccion;
    }

    public void setDireccion(DireccionOrden direccion) {
        this.direccion = direccion;
    }
}
