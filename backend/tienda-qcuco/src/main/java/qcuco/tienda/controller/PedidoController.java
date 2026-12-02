package qcuco.tienda.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import qcuco.tienda.dto.PedidoCrearDto;
import qcuco.tienda.dto.PedidoDto;
import qcuco.tienda.model.enums.EstadoPedido;
import qcuco.tienda.service.PedidoService;

import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    // Confirmar carrito y crear pedido
    @PostMapping
    public ResponseEntity<PedidoDto> crearPedido(@RequestBody PedidoCrearDto dto) {
        PedidoDto pedido = pedidoService.crearPedido(dto);
        return ResponseEntity.ok(pedido);
    }


    // Consultar mis pedidos con filtro opcional de estado
    @GetMapping
    public ResponseEntity<List<PedidoDto>> listarMisPedidos(
            @RequestParam(required = false) EstadoPedido estado
            ) {

        List<PedidoDto> pedidos = pedidoService.listarMisPedidos(estado);
        return ResponseEntity.ok(pedidos);
    }

    // Consultar un pedido propio
    @GetMapping("/{id}")
    public ResponseEntity<PedidoDto> consultarMiPedido(@PathVariable Long id) {
        PedidoDto pedido = pedidoService.consultarMiPedido(id);
        return ResponseEntity.ok(pedido);
    }

    // Cancelar pedido del usuario autenticado
    @PutMapping("/{id}/cancelar")
    public ResponseEntity<PedidoDto> cancelarPedido(@PathVariable Long id) {
        PedidoDto pedido = pedidoService.cancelarPedido(id);
        return ResponseEntity.ok(pedido);
    }
}
