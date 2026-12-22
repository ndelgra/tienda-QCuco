package qcuco.tienda.service;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import qcuco.tienda.dto.CarritoAnadirDto;
import qcuco.tienda.dto.CarritoDto;
import qcuco.tienda.dto.CarritoLineaDto;
import qcuco.tienda.exception.BadRequestException;
import qcuco.tienda.exception.InvalidStockException;
import qcuco.tienda.exception.ResourceNotFoundException;
import qcuco.tienda.model.Carrito;
import qcuco.tienda.model.LineaCarrito;
import qcuco.tienda.model.Producto;
import qcuco.tienda.model.Usuario;
import qcuco.tienda.repository.CarritoRepository;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class CarritoService {

    private final CarritoRepository carritoRepository;
    private final ProductoService productoService;
    private final UsuarioActualService usuarioActualService;

    // Valores definidos en application.properties
    @Value("${tienda.carrito.max-unidades-por-producto}")
    private int maxUnidades;

    @Value("${tienda.envio.coste}")
    private BigDecimal costeEnvio;

    @Value("${tienda.envio.gratis-desde}")
    private BigDecimal envioGratisDesde;

    public CarritoService(CarritoRepository carritoRepository, ProductoService productoService, UsuarioActualService usuarioActualService) {
        this.carritoRepository = carritoRepository;
        this.productoService = productoService;
        this.usuarioActualService = usuarioActualService;
    }

    // Muestra el carrito del usuario actual
    public CarritoDto ver() {
        Carrito carrito = obtenerCarrito(usuarioActualService.obtener());
        return convertirADto(carrito);
    }

    // Añade un producto al carrito
    public CarritoDto anadir(CarritoAnadirDto dto) {
        /*Comprueba si el producto a añadir está vacío, después si existe, si está disponible y si ya está en el carrito y
        * se actualiza el carro si existía o se crea un carrito nuevo*/
        if (dto.getProductoId() == null) {
            throw new BadRequestException("Hay que indicar el producto");
        }
        validarCantidad(dto.getCantidad());

        Producto producto = productoService.buscarEntidad(dto.getProductoId());
        comprobarActivo(producto);

        Carrito carrito = obtenerCarrito(usuarioActualService.obtener());
        LineaCarrito linea = buscarLinea(carrito, producto.getId());

        int cantidadNueva = dto.getCantidad();

        if (linea != null) {
            cantidadNueva += linea.getCantidad();
        }

        comprobarLimite(cantidadNueva);
        comprobarStock(producto, cantidadNueva);

        if (linea == null) {
            linea = new LineaCarrito(null, producto, cantidadNueva, carrito);
            carrito.getLineas().add(linea);
        } else {
            linea.setCantidad(cantidadNueva);
        }

        carritoRepository.save(carrito);

        return convertirADto(carrito);
    }

    // Cambia la cantidad de un producto del carrito
    public CarritoDto cambiarCantidad(Long productoId, Integer cantidad) {
        /*Busca el carrito del usuario actual y el producto, verificando que ya esté en el carrito,
        * después se cambia la cantidad manteniendo el límites*/
        validarCantidad(cantidad);

        Carrito carrito = obtenerCarrito(usuarioActualService.obtener());
        LineaCarrito linea = buscarLinea(carrito, productoId);

        if (linea == null) {
            throw new ResourceNotFoundException("Ese producto no está en tu carrito");
        }

        comprobarActivo(linea.getProducto());
        comprobarLimite(cantidad);
        comprobarStock(linea.getProducto(), cantidad);

        linea.setCantidad(cantidad);

        carritoRepository.save(carrito);

        return convertirADto(carrito);
    }

    // Quita un producto del carrito
    public CarritoDto quitar(Long productoId) {
        /*Busca el carrito del usuario actual y comprueba si un artículo ya forma parte del carro,
        * si está, lo elimina*/

        Carrito carrito = obtenerCarrito(usuarioActualService.obtener());
        LineaCarrito linea = buscarLinea(carrito, productoId);

        if (linea == null) {
            throw new ResourceNotFoundException("Ese producto no está en tu carrito");
        }

        carrito.getLineas().remove(linea);

        carritoRepository.save(carrito);

        return convertirADto(carrito);
    }

    // Vacia el carrito del usuario actual
    public void vaciar() {
        vaciar(usuarioActualService.obtener());
    }

    // Vacia el carrito de un usuario
    public void vaciar(Usuario usuario) {
        Carrito carrito = obtenerCarrito(usuario);
        carrito.getLineas().clear();

        carritoRepository.save(carrito);
    }

    // Busca el carrito de un usuario o crea uno nuevo
    public Carrito obtenerCarrito(Usuario usuario) {
        return carritoRepository.findByUsuario_id(usuario.getId()).orElseGet(() -> {
            Carrito nuevo = new Carrito(null, usuario, new ArrayList<>());
            return carritoRepository.save(nuevo);
        });
    }

    // Calcula los gastos de envio
    public BigDecimal calcularEnvio(BigDecimal subtotal) {
        if (subtotal.compareTo(envioGratisDesde) >= 0) {
            return BigDecimal.ZERO;
        }
        return costeEnvio;
    }

    // Busca una linea del carrito por producto
    private LineaCarrito buscarLinea(Carrito carrito, Long productoId) {
        for (LineaCarrito l : carrito.getLineas()) {
            if (l.getProducto().getId().equals(productoId)) {
                return l;
            }
        }
        return null;
    }

    // Comprueba que la cantidad sea valida
    private void validarCantidad(Integer cantidad) {
        if (cantidad == null || cantidad < 1) {
            throw new BadRequestException("La cantidad mínima es 1");
        }
    }

    // Comprueba que el producto esté disponible
    private void comprobarActivo(Producto p) {
        if (!Boolean.TRUE.equals(p.getActivo())) {
            throw new InvalidStockException("El producto " + p.getNombre() + " ya no está disponible");
        }
    }

    // Comprueba el limite de unidades
    private void comprobarLimite(int cantidad) {
        if (cantidad > maxUnidades) {
            throw new InvalidStockException("Solo puedes llevar " + maxUnidades + " unidades de cada producto");
        }
    }

    // Comprueba que haya stock suficiente
    private void comprobarStock(Producto p, int cantidad) {
        if (cantidad > p.getStock()) {
            throw new InvalidStockException("De " + p.getNombre() + " solo quedan " + p.getStock() + " unidades");
        }
    }

    // Convierte el carrito a DTO
    private CarritoDto convertirADto(Carrito carrito) {
        List<CarritoLineaDto> lineas = new ArrayList<>();
        BigDecimal subtotal = BigDecimal.ZERO;
        int numeroArticulos = 0;
        String aviso = "";

        for (LineaCarrito l : carrito.getLineas()) {
            Producto p = l.getProducto();
            BigDecimal subtotalLinea = p.getPrecio().multiply(BigDecimal.valueOf(l.getCantidad()));

            lineas.add(new CarritoLineaDto(p.getId(), p.getNombre(), p.getImagenUrl(), p.getPrecio(), l.getCantidad(), subtotalLinea));
            subtotal = subtotal.add(subtotalLinea);
            numeroArticulos += l.getCantidad();

            if (!Boolean.TRUE.equals(p.getActivo())) {
                aviso += "El producto " + p.getNombre() + " ya no está disponible. ";
            } else if (l.getCantidad() > p.getStock()) {
                aviso += "De " + p.getNombre() + " solo quedan " + p.getStock() + " unidades. ";
            }
        }

        //Cálculo de gastos de envío
        BigDecimal gastosEnvio = BigDecimal.ZERO;
        if (!carrito.getLineas().isEmpty()) {
            gastosEnvio = calcularEnvio(subtotal);
        }

        BigDecimal restante = envioGratisDesde.subtract(subtotal);
        if (restante.compareTo(BigDecimal.ZERO) < 0) {
            restante = BigDecimal.ZERO;
        }

        return new CarritoDto(lineas, numeroArticulos, subtotal, gastosEnvio, subtotal.add(gastosEnvio), restante, aviso.trim());
    }
}