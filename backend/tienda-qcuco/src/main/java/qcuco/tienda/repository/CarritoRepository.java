package qcuco.tienda.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import qcuco.tienda.model.Carrito;

import java.util.Optional;

public interface CarritoRepository extends JpaRepository<Carrito, Long> {

    // Buscar el carrito de un usuario
    Optional<Carrito> findByUsuario_id(Long usuarioId);
}
