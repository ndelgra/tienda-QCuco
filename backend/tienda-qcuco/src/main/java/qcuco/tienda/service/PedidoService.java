package qcuco.tienda.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import qcuco.tienda.dto.PedidoCambiarEstadoDto;
import qcuco.tienda.dto.PedidoCrearDto;
import qcuco.tienda.dto.PedidoDto;
import qcuco.tienda.dto.PedidoLineaDto;
import qcuco.tienda.exception.BadRequestException;
import qcuco.tienda.exception.ConflictException;
import qcuco.tienda.exception.ResourceNotFoundException;
import qcuco.tienda.model.*;
import qcuco.tienda.model.enums.EstadoPedido;
import qcuco.tienda.repository.PedidoRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

// Servicio engargado de gestionar los pedidos de los usuarios y administradores.

@Service
@Transactional
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ProductoService productoService;
    private final UsuarioActualService usuarioActualService;
    private final CarritoService carritoService;

    // Constructor: inicializar los servicios necesarios.
    public PedidoService(PedidoRepository pedidoRepository, ProductoService productoService, UsuarioActualService usuarioActualService, CarritoService carritoService) {
        this.pedidoRepository = pedidoRepository;
        this.productoService = productoService;
        this.usuarioActualService = usuarioActualService;
        this.carritoService = carritoService;
    }

    // Buscar pedido por su ID
    private Pedido buscarPorId(Long id) {
        return pedidoRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Pedido no encontrado"));
    }

    // Convertir un pedido en su DTO
    private PedidoDto convertirADto(Pedido pedido) {
        List<PedidoLineaDto> lineasDto = new ArrayList<>();

        for (LineaPedido linea : pedido.getLineas()) {
            PedidoLineaDto lineaDto = new PedidoLineaDto(
                    linea.getProducto().getId(),
                    linea.getNombreProducto(),
                    linea.getPrecioUnitario(),
                    linea.getCantidad(),
                    linea.getSubtotal()
            );
            lineasDto.add(lineaDto);
        }

        return new PedidoDto(
                pedido.getId(),
                pedido.getCodigo(),
                pedido.getFecha(),
                pedido.getEstado(),
                pedido.getDireccionEnvio(),
                pedido.getSubtotal(),
                pedido.getGastosEnvio(),
                pedido.getTotal(),
                lineasDto
        );
    }

    // POST /api/pedidos
    // Confirmar carrito y crear pedido
    public PedidoDto crearPedido(PedidoCrearDto dto) {

        // Comprobar que se ha indicado una dirección de envio
        if (dto == null || dto.getDireccionEnvio() == null || dto.getDireccionEnvio().isBlank()) {
            throw new BadRequestException("La dirección de envío es obligatoria");
        }

        // Obtener el usuario y su carrito
        Usuario usuario = usuarioActualService.obtener();
        Carrito carrito = carritoService.obtenerCarrito(usuario);

        // Comprobar que el carrito no esta vacio
        if (carrito.getLineas().isEmpty()) {
            throw new BadRequestException("No puedes realizar un pedido con el carrito vacío");
        }

        BigDecimal subtotal = BigDecimal.ZERO;
        List<LineaPedido> lineasPedido = new ArrayList<>();

        // Comprobar el stock y preparar las lineas del pedido
        for (LineaCarrito linea : carrito.getLineas()) {
            Producto producto = linea.getProducto();
            int cantidad = linea.getCantidad();

            if (!Boolean.TRUE.equals(producto.getActivo()) || producto.getStock() < cantidad) {
                throw new ConflictException("No hay stock suficiente de " + producto.getNombre());
            }

            BigDecimal precio = producto.getPrecio();
            BigDecimal subtotalLinea = precio.multiply(BigDecimal.valueOf(cantidad));

            lineasPedido.add(new LineaPedido(
                    producto,
                    producto.getNombre(),
                    precio,
                    cantidad,
                    subtotalLinea
            ));

            subtotal = subtotal.add(subtotalLinea);
        }

        // Calcular los gastos de envio y el total
        BigDecimal gastosEnvio = carritoService.calcularEnvio(subtotal);
        BigDecimal total = subtotal.add(gastosEnvio);

        Pedido pedido = new Pedido(
                null,
                "TMP-" + UUID.randomUUID().toString().substring(0, 20),
                usuario,
                LocalDate.now(),
                EstadoPedido.PENDIENTE,
                dto.getDireccionEnvio(),
                subtotal,
                gastosEnvio,
                total,
                new ArrayList<>()
        );

        // Relacionar las lineas con el pedido
        for (LineaPedido linea : lineasPedido) {
            linea.setPedido(pedido);
            pedido.getLineas().add(linea);
        }

        // Descontar el stock de los productos
        for (LineaPedido linea : lineasPedido) {
            Producto producto = productoService.buscarEntidad(linea.getProducto().getId());
            producto.setStock(producto.getStock() - linea.getCantidad());
        }

        // Guardar el pedido
        pedidoRepository.save(pedido);

        // Generar el codigo del pedido con el ID generado por JPA
        pedido.setCodigo("PED-" + pedido.getId());

        // Vaciar el carrito
        carritoService.vaciar(usuario);

        return convertirADto(pedido);
    }

    // GET /api/pedidos
    // Consultar los pedidos del usuario autenticado, opcionalmente filtrados por estado.
    public List<PedidoDto> listarMisPedidos(EstadoPedido estado) {
        Long usuarioId = usuarioActualService.obtener().getId();

        List<Pedido> pedidosUsuario = pedidoRepository.findByUsuario_Id(usuarioId);
        List<PedidoDto> misPedidos = new ArrayList<>();


        for (Pedido p : pedidosUsuario) {
            if (estado == null || p.getEstado() == estado) {
                misPedidos.add(convertirADto(p));
            }
        }
        return misPedidos;
    }

    // GET /api/pedidos/{id}
    // Consultar un pedido concreto del usuario autenticado
    public PedidoDto consultarMiPedido(Long id) {
        Pedido pedido = buscarPorId(id);

        Long usuarioId = usuarioActualService.obtener().getId();

        if (!pedido.getUsuario().getId().equals(usuarioId)) {
            throw new ResourceNotFoundException("Pedido no encontrado");
        }
        return convertirADto(pedido);
    }

    // PUT /api/pedidos/{id}/cancelar
    // Cancelar un pedido y devolver sus productos al stock.
    public PedidoDto cancelarPedido(Long id) {
        Pedido pedido = buscarPorId(id);
        Long usuarioId = usuarioActualService.obtener().getId();

        if (!pedido.getUsuario().getId().equals(usuarioId)) {
            throw new ResourceNotFoundException("Pedido no encontrado");
        }

        if (!pedido.getEstado().puedeCambiarA(EstadoPedido.CANCELADO)) {
            throw new ConflictException("No se puede cancelar este pedido");
        }

        // Devolver los productos al stock
        for (LineaPedido linea : pedido.getLineas()) {
            Producto producto = productoService.buscarEntidad(linea.getProducto().getId());
            producto.setStock(producto.getStock() + linea.getCantidad());
        }

        pedido.setEstado(EstadoPedido.CANCELADO);
        return convertirADto(pedido);
    }

    // GET /api/admin/pedidos?estado=&desde=&hasta=&email=
    // Consultar todos los pedidos con filtros opcionales
    public List<PedidoDto> listarTodosLosPedidos(EstadoPedido estado, LocalDate desde, LocalDate hasta, String email) {

        List<PedidoDto> resultado = new ArrayList<>();

        for (Pedido p : pedidoRepository.findAll()) {

            if (estado != null && p.getEstado() != estado) {
                continue;
            }

            if (desde != null && p.getFecha().isBefore(desde)) {
                continue;
            }

            if (hasta != null && p.getFecha().isAfter(hasta)) {
                continue;
            }

            if (email != null && !email.isBlank() && !p.getUsuario().getEmail().equalsIgnoreCase(email)) {
                continue;
            }

            resultado.add(convertirADto(p));
        }
        return resultado;
    }

    // GET /api/admin/pedidos/{id}
    // Consultar un pedido concreto como administrador
    public PedidoDto consultarPedidoAdmin(Long id) {
        Pedido pedido = buscarPorId(id);

        return convertirADto(pedido);
    }

    // PUT /api/admin/pedidos/{id}/estado
    // Cambiar el estado de un pedido como administrador
    public PedidoDto cambiarEstadoPedidoAdmin(Long id, PedidoCambiarEstadoDto dto) {
        Pedido pedido = buscarPorId(id);

        if (dto == null || dto.getEstado() == null) {
            throw new BadRequestException("Debes indicar el nuevo estado");
        }

        if (!pedido.getEstado().puedeCambiarA(dto.getEstado())) {
            throw new ConflictException("No se puede cambiar de " + pedido.getEstado() + " a " +  dto.getEstado());
        }

        // Si se cancela el pedido, devolver los productos al stock
        if (dto.getEstado() == EstadoPedido.CANCELADO) {
            for (LineaPedido linea : pedido.getLineas()) {
                Producto producto = productoService.buscarEntidad(linea.getProducto().getId());
                producto.setStock(producto.getStock() + linea.getCantidad());
            }
        }

        pedido.setEstado(dto.getEstado());
        return convertirADto(pedido);
    }
}
