package qcuco.tienda.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import qcuco.tienda.dto.CategoriaDto;
import qcuco.tienda.dto.ProductoResumenDto;
import qcuco.tienda.service.CategoriaService;
import qcuco.tienda.service.ProductoService;

import java.util.List;

@RestController
@RequestMapping("/api/categorias")
public class CategoriaController {

    private final CategoriaService categoriaService;
    private final ProductoService productoService;

    public CategoriaController(CategoriaService categoriaService, ProductoService productoService) {
        this.categoriaService = categoriaService;
        this.productoService = productoService;
    }

    //Listar categorías
    @GetMapping
    public ResponseEntity<List<CategoriaDto>> listarCategorias() {
        List<CategoriaDto> c = categoriaService.listar();
        return ResponseEntity.ok(c);
    }

    //Consultar categorías
    @GetMapping("/{id}")
    public ResponseEntity<CategoriaDto> consultarCategorias(@PathVariable Long id) {
        CategoriaDto c = categoriaService.consultar(id);
        return ResponseEntity.ok(c);
    }

    // Listar productos de una categoria
    @GetMapping("/{id}/productos")
    public ResponseEntity<List<ProductoResumenDto>> listarProductosPorCategoria(
            @PathVariable Long id) {
        List<ProductoResumenDto> productos = productoService.listarPorCategoria(id);

        return ResponseEntity.ok(productos);
    }
}
