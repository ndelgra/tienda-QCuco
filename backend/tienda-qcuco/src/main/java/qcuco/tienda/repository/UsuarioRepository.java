package qcuco.tienda.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import qcuco.tienda.model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
}
