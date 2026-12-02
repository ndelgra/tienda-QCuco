package qcuco.tienda.service;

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

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class CarritoService {

    private final List<Carrito> carritos = new ArrayList<>();
    private long idCarritoGenerada = 1;
    private long idLineaGenerada = 1;

    private final ProductoService productoService;
    private final UsuarioActualService usuarioActualService;

    // Valores que hemos definido en application.properties
    @Value("${tienda.carrito.max-unidades-por-producto}")
    private int maxUnidades;

    @Value("${tienda.envio.coste}")
    private BigDecimal costeEnvio;

    @Value("${tienda.envio.gratis-desde}")
    private BigDecimal envioGratisDesde;

    public CarritoService(ProductoService productoService, UsuarioActualService usuarioActualService) {
        this.productoService = productoService;
        this.usuarioActualService = usuarioActualService;
    }

    public CarritoDto ver() {
        //Enseña el carrito del usuario actual
        Carrito carrito = obtenerCarrito(usuarioActualService.obtener());
        return convertirADto(carrito);
    }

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
            carrito.getLineas().add(new LineaCarrito(idLineaGenerada++, producto, cantidadNueva, carrito));
        } else {
            linea.setCantidad(cantidadNueva);
        }

        return convertirADto(carrito);
    }

    public CarritoDto cambiarCantidad(Long productoId, Integer cantidad) {
        /*Busca el carrito del usuario actual y el producto, verificando que ya esté en el carrito,
        * después se cambia la cantidad manteniendo el límited*/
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

        return convertirADto(carrito);
    }

    public CarritoDto quitar(Long productoId) {
        /*Busca el carrito del usuario actual y comprueba si un artículo ya forma parte del carro,
        * si está, lo elimina*/
        Carrito carrito = obtenerCarrito(usuarioActualService.obtener());
        LineaCarrito linea = buscarLinea(carrito, productoId);
        if (linea == null) {
            throw new ResourceNotFoundException("Ese producto no está en tu carrito");
        }

        carrito.getLineas().remove(linea);

        return convertirADto(carrito);
    }

    public void vaciar() {
        //Se vacía el carrito del usuario actual
        vaciar(usuarioActualService.obtener());
    }

    public void vaciar(Usuario usuario) {
        //Se busca un carrito y se vacía
        obtenerCarrito(usuario).getLineas().clear();
    }

    public Carrito obtenerCarrito(Usuario usuario) {
        //obtiene el carrito de un usuario, si no existe ninguno se crea uno nuevo
        for (Carrito c : carritos) {
            if (c.getUsuario().getId().equals(usuario.getId())) {
                return c;
            }
        }

        Carrito nuevo = new Carrito(idCarritoGenerada++, usuario, new ArrayList<>());
        carritos.add(nuevo);
        return nuevo;
    }

    public BigDecimal calcularEnvio(BigDecimal subtotal) {
        //Calcula gastos de envío para el pedido
        if (subtotal.compareTo(envioGratisDesde) >= 0) {
            return BigDecimal.ZERO;
        }
        return costeEnvio;
    }

    private LineaCarrito buscarLinea(Carrito carrito, Long productoId) {
        //Busca en qué carrito se encuentra el producto
        for (LineaCarrito l : carrito.getLineas()) {
            if (l.getProducto().getId().equals(productoId)) {
                return l;
            }
        }
        return null;
    }

    private void validarCantidad(Integer cantidad) {
        if (cantidad == null || cantidad < 1) {
            throw new BadRequestException("La cantidad mínima es 1");
        }
    }

    private void comprobarActivo(Producto p) {
        if (!Boolean.TRUE.equals(p.getActivo())) {
            throw new InvalidStockException("El producto " + p.getNombre() + " ya no está disponible");
        }
    }

    private void comprobarLimite(int cantidad) {
        if (cantidad > maxUnidades) {
            throw new InvalidStockException("Solo puedes llevar " + maxUnidades + " unidades de cada producto");
        }
    }

    // Tiene que haber stock suficiente
    private void comprobarStock(Producto p, int cantidad) {
        if (cantidad > p.getStock()) {
            throw new InvalidStockException("De " + p.getNombre() + " solo quedan " + p.getStock() + " unidades");
        }
    }

    private CarritoDto convertirADto(Carrito carrito) {
        //Conversión a DTO y añade avisos si el producto deja de estar disponible o si su stock es inferior al del carrito del usuario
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

        //Cáculo de gastos de envío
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