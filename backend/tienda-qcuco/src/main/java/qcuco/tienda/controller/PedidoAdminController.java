package qcuco.tienda.controller;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import qcuco.tienda.dto.PedidoCambiarEstadoDto;
import qcuco.tienda.dto.PedidoDto;
import qcuco.tienda.model.enums.EstadoPedido;
import qcuco.tienda.service.PedidoService;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/admin/pedidos")
public class PedidoAdminController {

    private final PedidoService pedidoService;

    public PedidoAdminController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    // Consultar todos los pedidos con filtros opcionales
    @GetMapping
    public ResponseEntity<List<PedidoDto>> listarTodosLosPedidos(
            @RequestParam(required = false) EstadoPedido estado,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate desde,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate hasta,
            @RequestParam(required = false) String email
            ) {

        List<PedidoDto> pedidos = pedidoService.listarTodosLosPedidos(estado, desde, hasta, email);

        return ResponseEntity.ok(pedidos);
    }

    // Consultar cualquier pedido como administrador
    @GetMapping("/{id}")
    public ResponseEntity<PedidoDto> consultarPedidoAdmin(@PathVariable Long id) {
        PedidoDto pedido = pedidoService.consultarPedidoAdmin(id);

        return ResponseEntity.ok(pedido);
    }

    // Cambiar el estado de un pedido como administrador
    @PutMapping("/{id}/estado")
    public ResponseEntity<PedidoDto> cambiarEstadoPedidoAdmin(
            @PathVariable Long id,
            @RequestBody PedidoCambiarEstadoDto dto
            ) {

        PedidoDto pedido = pedidoService.cambiarEstadoPedidoAdmin(id, dto);
        return ResponseEntity.ok(pedido);
    }
}
