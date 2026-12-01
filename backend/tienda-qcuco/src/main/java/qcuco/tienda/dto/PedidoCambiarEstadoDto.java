
package qcuco.tienda.dto;

import qcuco.tienda.model.enums.EstadoPedido;

public class PedidoCambiarEstadoDto {

    private EstadoPedido estado;

    public PedidoCambiarEstadoDto() {
    }

    public PedidoCambiarEstadoDto(EstadoPedido estado) {
        this.estado = estado;
    }

    public EstadoPedido getEstado() {
        return estado;
    }

    public void setEstado(EstadoPedido estado) {
        this.estado = estado;
    }
}
