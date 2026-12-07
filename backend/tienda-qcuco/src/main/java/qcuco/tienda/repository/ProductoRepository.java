package qcuco.tienda.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import qcuco.tienda.model.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
}
