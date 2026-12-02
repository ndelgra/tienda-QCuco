package qcuco.tienda.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import qcuco.tienda.dto.CarritoAnadirDto;
import qcuco.tienda.dto.CarritoDto;
import qcuco.tienda.service.CarritoService;

@RestController
@RequestMapping("/api/carrito")
public class CarritoController {

    private final CarritoService carritoService;

    public CarritoController(CarritoService carritoService) {
        this.carritoService = carritoService;
    }

    @GetMapping
    public ResponseEntity<CarritoDto> ver() {
        return ResponseEntity.ok(carritoService.ver());
    }

    @PostMapping("/lineas")
    public ResponseEntity<CarritoDto> anadir(@RequestBody CarritoAnadirDto dto) {
        return ResponseEntity.ok(carritoService.anadir(dto));
    }

    @PutMapping("/lineas/{productoId}")
    public ResponseEntity<CarritoDto> cambiarCantidad(@PathVariable Long productoId, @RequestBody CarritoAnadirDto dto) {
        return ResponseEntity.ok(carritoService.cambiarCantidad(productoId, dto.getCantidad()));
    }

    @DeleteMapping("/lineas/{productoId}")
    public ResponseEntity<CarritoDto> quitar(@PathVariable Long productoId) {
        return ResponseEntity.ok(carritoService.quitar(productoId));
    }

    @DeleteMapping
    public ResponseEntity<Void> vaciar() {
        carritoService.vaciar();
        return ResponseEntity.noContent().build();
    }
}