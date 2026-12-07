package qcuco.tienda.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import qcuco.tienda.model.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}
