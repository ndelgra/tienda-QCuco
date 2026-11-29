package qcuco.tienda.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import qcuco.tienda.dto.ProductoCrearDto;
import qcuco.tienda.dto.ProductoDetalleDto;
import qcuco.tienda.dto.ProductoResumenDto;
import qcuco.tienda.dto.StockDto;
import qcuco.tienda.service.ProductoService;

import java.util.List;

@RestController
@RequestMapping("/api/admin/productos")

public class ProductoAdminController {

    private final ProductoService productoService;

    public ProductoAdminController(ProductoService productoService) {
        this.productoService = productoService;
    }

    // Listar todos los productos (incluidos los retirados)
    @GetMapping
    public ResponseEntity<List<ProductoResumenDto>> listarTodos() {
        List<ProductoResumenDto> productos = productoService.listarTodos();
        return ResponseEntity.ok(productos);
    }

    @PostMapping
    public ResponseEntity<ProductoResumenDto> crear(@RequestBody ProductoCrearDto dto) {
        ProductoResumenDto producto = productoService.crear(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(producto);
    }

    // Modificar un producto
    @PutMapping("/{id}")
    public ResponseEntity<ProductoResumenDto> modificar(
            @PathVariable Long id,
            @RequestBody ProductoCrearDto dto) {
        ProductoResumenDto producto = productoService.modificar(id, dto);
        return ResponseEntity.ok(producto);
    }

    // Retirar un producto
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> retirar(@PathVariable Long id) {
        productoService.retirar(id);
        return ResponseEntity.noContent().build();
    }

    // Actualizar el stock de un producto
    @PutMapping("/{id}/stock")
    public ResponseEntity<ProductoResumenDto> actualizarStock(
            @PathVariable Long id,
            @RequestBody StockDto dto){
        ProductoResumenDto producto = productoService.actualizarStock(id, dto);
        return ResponseEntity.ok(producto);
    }

    // Reactivar un producto retirado
    @PutMapping("/{id}/reactivar")
    public ResponseEntity<ProductoResumenDto> reactivar(@PathVariable Long id){
        ProductoResumenDto producto = productoService.reactivar(id);
        return ResponseEntity.ok(producto);
    }

    @GetMapping("/stock-bajo")
    public ResponseEntity<List<ProductoDetalleDto>> stockBajo(
            @RequestParam(defaultValue = "5") int umbral) {

                List<ProductoDetalleDto> productos = productoService.stockBajo(umbral);
                return ResponseEntity.ok(productos);
    }
}
