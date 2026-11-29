package qcuco.tienda.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import qcuco.tienda.dto.ProductoDetalleDto;
import qcuco.tienda.dto.ProductoFiltroDto;
import qcuco.tienda.dto.ProductoResumenDto;
import qcuco.tienda.service.ProductoService;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    // Consultar producto por su ID
    @GetMapping("/{id}")
    public ResponseEntity<ProductoDetalleDto> consultarProducto(@PathVariable Long id){
        ProductoDetalleDto p = productoService.consultar(id);
        return ResponseEntity.ok(p);
    }

    // Listar productos destacados
    @GetMapping("/destacados")
    public ResponseEntity<List<ProductoResumenDto>> listarDestacados() {
        List<ProductoResumenDto> productos = productoService.listarDestacados();
        return ResponseEntity.ok(productos);
    }

    @GetMapping("/sku/{sku}")
    public ResponseEntity<ProductoDetalleDto> porSku(@PathVariable String sku) {

        ProductoDetalleDto producto = productoService.consultarPorSku(sku);

        return ResponseEntity.ok(producto);
    }

    @GetMapping
    public ResponseEntity<List<ProductoResumenDto>> listar(
            @ModelAttribute ProductoFiltroDto filtros) {

        List<ProductoResumenDto> productos = productoService.listar(filtros);

        return ResponseEntity.ok(productos);
    }

}
