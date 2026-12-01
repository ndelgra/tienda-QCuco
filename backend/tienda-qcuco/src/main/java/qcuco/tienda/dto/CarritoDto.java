package qcuco.tienda.dto;

import java.math.BigDecimal;
import java.util.List;

public class CarritoDto {
    private List<CarritoLineaDto> lineas;
    private Integer numeroArticulos;
    private BigDecimal subtotal;
    private BigDecimal gastosEnvio;
    private BigDecimal total;
    private BigDecimal importeRestanteEnvioGratis;
    private String aviso;

    public CarritoDto(List<CarritoLineaDto> lineas, Integer numeroArticulos, BigDecimal subtotal, BigDecimal gastosEnvio, BigDecimal total, BigDecimal importeRestanteEnvioGratis, String aviso) {
        this.lineas = lineas;
        this.numeroArticulos = numeroArticulos;
        this.subtotal = subtotal;
        this.gastosEnvio = gastosEnvio;
        this.total = total;
        this.importeRestanteEnvioGratis = importeRestanteEnvioGratis;
        this.aviso = aviso;
    }

    public List<CarritoLineaDto> getLineas() {
        return lineas;
    }

    public void setLineas(List<CarritoLineaDto> lineas) {
        this.lineas = lineas;
    }

    public Integer getNumeroArticulos() {
        return numeroArticulos;
    }

    public void setNumeroArticulos(Integer numeroArticulos) {
        this.numeroArticulos = numeroArticulos;
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(BigDecimal subtotal) {
        this.subtotal = subtotal;
    }

    public BigDecimal getGastosEnvio() {
        return gastosEnvio;
    }

    public void setGastosEnvio(BigDecimal gastosEnvio) {
        this.gastosEnvio = gastosEnvio;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public BigDecimal getImporteRestanteEnvioGratis() {
        return importeRestanteEnvioGratis;
    }

    public void setImporteRestanteEnvioGratis(BigDecimal importeRestanteEnvioGratis) {
        this.importeRestanteEnvioGratis = importeRestanteEnvioGratis;
    }

    public String getAviso() {
        return aviso;
    }

    public void setAviso(String aviso) {
        this.aviso = aviso;
    }
}
