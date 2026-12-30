package qcuco.tienda.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import qcuco.tienda.model.Pedido;

import java.util.List;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
    List<Pedido> findByUsuario_Id(Long usuarioId);
}
