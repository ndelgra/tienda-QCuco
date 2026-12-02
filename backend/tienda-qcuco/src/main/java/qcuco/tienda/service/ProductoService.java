package qcuco.tienda.service;

import org.springframework.stereotype.Service;
import qcuco.tienda.dto.*;
import qcuco.tienda.exception.BadRequestException;
import qcuco.tienda.exception.DuplicatedException;
import qcuco.tienda.exception.InvalidStockException;
import qcuco.tienda.exception.ResourceNotFoundException;
import qcuco.tienda.model.Categoria;
import qcuco.tienda.model.Producto;
import qcuco.tienda.model.enums.DireccionOrden;
import qcuco.tienda.model.enums.OrdenProducto;
import qcuco.tienda.model.enums.Sexo;

import java.math.BigDecimal;
import java.text.Normalizer;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

// Servicio encargado de gestionar los productos de la tienda.

@Service
public class ProductoService {
    private List<Producto> productos = new ArrayList<>();
    private long idGenerada = 1;

    private final CategoriaService categoriaService;

    // Constructor: Inicializar el servicio y cargar productos de ejemplo
    public ProductoService(CategoriaService categoriaService){
        this.categoriaService = categoriaService;

        // Camisetas
        productos.add(new Producto(
                idGenerada++,
                "CAM-001",
                "Polo de bebé",
                "Polo de bebé de manga corta, textura seersucker",
                new BigDecimal("9.99"),
                15,
                "https://dam.elcorteingles.es/producto/www-001086413701508-s0.jpg?impolicy=frontWebHQ",
                false,
                LocalDate.now(),
                obtenerCategoria(1),
                Sexo.NINIO,
                true,
                "9-12 meses",
                "Blanco roto"
        ));

        productos.add(new Producto(
                idGenerada++,
                "CAM-002",
                "Camiseta de bebé",
                "Camiseta de bebé de manga larga, 100% algodón y con estampado",
                new BigDecimal("12.99"),
                10,
                "https://dam.elcorteingles.es/producto/www-5605300232882-00.jpg?impolicy=frontWebHQ",
                false,
                LocalDate.now(),
                obtenerCategoria(1),
                Sexo.NINIA,
                true,
                "12-18 meses",
                "Rosa"
        ));

        productos.add(new Producto(
                idGenerada++,
                "CAM-003",
                "Camiseta con cuello",
                "Camiseta basica de manga larga, con cuello para bebé",
                new BigDecimal("5.99"),
                20,
                "https://dam.elcorteingles.es/producto/www-001089950717150-s0.jpg?impolicy=frontWebHQ",
                false,
                LocalDate.now(),
                obtenerCategoria(1),
                Sexo.UNISEX,
                true,
                "6-9 meses",
                "Blanco"
        ));

        productos.add(new Producto(
                idGenerada++,
                "CAM-004",
                "Camiseta Tommy Hilfiger",
                "Camiseta de niño de manga corta, de Tommy Hilfiger",
                new BigDecimal("19.90"),
                12,
                "https://dam.elcorteingles.es/producto/www-001096410503054-s0.jpg?impolicy=frontWebHQ",
                true,
                LocalDate.now(),
                obtenerCategoria(1),
                Sexo.NINIO,
                true,
                "12-18 meses",
                "Blanco"
        ));

        //Pantalones
        productos.add(new Producto(
                idGenerada++,
                "PAN-001",
                "Pantalon de niña con cinturon",
                "Pantalón de bebé niña 100% algodón y con cinturón floral",
                new BigDecimal("22.99"),
                10,
                "https://dam.elcorteingles.es/producto/www-5605300101331-00.jpg?impolicy=frontWebHQ",
                false,
                LocalDate.now(),
                obtenerCategoria(2),
                Sexo.NINIA,
                true,
                "9-12 meses",
                "Azul"
        ));

        productos.add(new Producto(
                idGenerada++,
                "PAN-002",
                "Pantalon de pierna ancha",
                "Pantalón de bebé con pierna ancha y cintura elástica",
                new BigDecimal("24.95"),
                15,
                "https://dam.elcorteingles.es/producto/www-001041240204739-00.jpg?impolicy=frontWebHQ",
                false,
                LocalDate.now(),
                obtenerCategoria(2),
                Sexo.NINIA,
                true,
                "12-18 meses",
                "Rosa palo"
        ));

        productos.add(new Producto(
                idGenerada++,
                "PAN-003",
                "Pantalón vaquero cargo",
                "Pantalón de bebé cargo, pierna ancha y con bolsillos",
                new BigDecimal("17.99"),
                15,
                "https://dam.elcorteingles.es/producto/www-001086400501341-s0.jpg?impolicy=frontWebHQ",
                false,
                LocalDate.now(),
                obtenerCategoria(2),
                Sexo.NINIO,
                true,
                "6-9 meses",
                "Azul Pálido"
        ));

        productos.add(new Producto(
                idGenerada++,
                "PAN-004",
                "Pantalón largo de bebé",
                "Pantalón largo de bebé con bolsillos",
                new BigDecimal("30"),
                0,
                "https://dam.elcorteingles.es/producto/www-001032824200532-00.jpg?impolicy=frontWebHQ",
                false,
                LocalDate.now(),
                obtenerCategoria(2),
                Sexo.UNISEX,
                true,
                "6 meses",
                "Vainilla"
        ));


        // Abrigos
        productos.add(new Producto(
                idGenerada++,
                "ABR-001",
                "Parka de bebé",
                "Parka engomada de bebé, estampada de STITCH",
                new BigDecimal("32.99"),
                5,
                "https://dam.elcorteingles.es/producto/www-001052116700361-00.jpg?impolicy=frontWebHQ",
                false,
                LocalDate.now(),
                obtenerCategoria(3),
                Sexo.NINIA,
                true,
                "18 meses",
                "Blanco"
        ));

        productos.add(new Producto(
                idGenerada++,
                "ABR-002",
                "Abrigo de bebé",
                "Abrigo de niño acolchado con capucha",
                new BigDecimal("61.95"),
                5,
                "https://dam.elcorteingles.es/producto/www-8447333419673-00.jpg?impolicy=frontWebHQ",
                false,
                LocalDate.now(),
                obtenerCategoria(3),
                Sexo.NINIO,
                true,
                "12-18 meses",
                "Azul Marino"
        ));

        productos.add(new Producto(
                idGenerada++,
                "ABR-003",
                "Abrigo de vestir",
                "Abrigo de vestir de niña, acolchado y con capucha",
                new BigDecimal("29.99"),
                10,
                "https://dam.elcorteingles.es/producto/www-001089988904291-s0.jpg?impolicy=frontWebHQ",
                false,
                LocalDate.now(),
                obtenerCategoria(3),
                Sexo.NINIA,
                true,
                "18-24 meses",
                "Rosa"
        ));

        productos.add(new Producto(
                idGenerada++,
                "ABR-004",
                "Plumas de bebé",
                "Plumas de bebé acolchado con capucha, estampado del espacio",
                new BigDecimal("54.95"),
                10,
                "https://dam.elcorteingles.es/producto/www-001041230001822-00.jpg?impolicy=frontWebHQ",
                false,
                LocalDate.now(),
                obtenerCategoria(3),
                Sexo.NINIO,
                false,
                "12-18 meses",
                "Azul"
        ));
    }

    //Validar datos recibidos de un producto antes de crear o modificar un producto
    private void validar(ProductoCrearDto dto, Long idActual) {

        if (dto == null) {
            throw new BadRequestException("Los datos del producto son obligatorios");
        }

        List<String> errores = new ArrayList<>();

        // Campos obligatorios
        if (dto.getSku() == null || dto.getSku().isBlank()) {
            errores.add("El SKU es obligatorio");
        }

        if (dto.getNombre() == null || dto.getNombre().isBlank()) {
            errores.add("El nombre es obligatorio");
        }

        if (dto.getDescripcion() == null || dto.getDescripcion().isBlank()) {
            errores.add("La descripción es obligatoria");
        }

        if (dto.getImagenUrl() == null || dto.getImagenUrl().isBlank()) {
            errores.add("La imagen es obligatoria");
        }

        if (dto.getPrecio() == null || dto.getPrecio().signum() <= 0) {
            errores.add("El precio debe ser mayor que cero");
        }

        if (dto.getStock() == null || dto.getStock() < 0) {
            errores.add("El stock no puede ser negativo");
        }

        if (dto.getDestacado() == null) {
            errores.add("Debes indicar si el producto es destacado");
        }

        if (dto.getCategoriaId() == null) {
            errores.add("La categoría es obligatoria");
        }

        if (dto.getSexo() == null) {
            errores.add("El sexo es obligatorio");
        }

        // Si hay errores, se devuelven juntos
        if (!errores.isEmpty()) {
            throw new BadRequestException(String.join("; ", errores));
        }

        // Comprobar que la categoría existe
        boolean categoriaExiste = categoriaService.listar().stream()
                .anyMatch(c -> c.getId() == dto.getCategoriaId());

        if (!categoriaExiste) {
            throw new BadRequestException("La categoría indicada no existe");
        }

        // Comprobar que el SKU no está duplicado
        String sku = dto.getSku().trim().toUpperCase();

        boolean repetido = productos.stream()
                .anyMatch(p -> p.getSku().equalsIgnoreCase(sku)
                        && !p.getId().equals(idActual));

        if (repetido) {
            throw new DuplicatedException("Ya existe un producto con ese SKU");
        }
    }

    // Buscar una categoria y obtener sus datos
    private Categoria obtenerCategoria(long id) {
        CategoriaDto dto = categoriaService.consultar(id);

        return new Categoria(dto.getId(),  dto.getNombre(), dto.getDescripcion());
    }


    // Comprobar si una categoría tiene productos asociados
    public boolean tieneProductos(long idCategoria) {
        for (Producto p : productos) {
            if (p.getCategoria().getId().equals(idCategoria)) {
                return true;
            }
        }
        return false;
    }

    // Buscar productos por su ID
    public Producto buscarEntidad(long id) {
        for (Producto p : productos) {
            if  (p.getId().equals(id)) {
                return p;
            }
        }
        throw new ResourceNotFoundException("No se ha encontrado el producto");
    }

    // GET /api/productos/{id}
    // Ver detalles de un producto activo
    public ProductoDetalleDto consultar(Long id) {
        for (Producto p : productos) {
            if (p.getId().equals(id) && p.getActivo() == true) {
                return new ProductoDetalleDto(
                        p.getId(),
                        p.getNombre(),
                        p.getDescripcion(),
                        p.getPrecio(),
                        p.getStock(),
                        p.getImagenUrl(),
                        p.getCategoria().getNombre(),
                        p.getSexo(),
                        p.getTalla(),
                        p.getColor()
                );
            }
        }
        throw new ResourceNotFoundException("No se ha encontrado el producto");
    }

    // GET /api/productos/destacados
    // Ver productos activos destacados
    public List<ProductoResumenDto> listarDestacados() {
        List<ProductoResumenDto> destacados = new ArrayList<>();

        for  (Producto p : productos) {
            if (p.getDestacado() && p.getActivo() == true) {
                destacados.add(new ProductoResumenDto(
                        p.getId(),
                        p.getNombre(),
                        p.getPrecio(),
                        p.getImagenUrl(),
                        p.getDestacado(),
                        p.getCategoria().getNombre(),
                        p.getSexo()
                ));
            }
        }
        return destacados;
    }

    // GET /api/admin/productos
    // Listar todos los productos, incluidos los retirados
    public List<ProductoResumenDto> listarTodos() {
        List<ProductoResumenDto> lista = new ArrayList<>();

        for (Producto p : productos) {
            lista.add(new ProductoResumenDto(
                    p.getId(),
                    p.getNombre(),
                    p.getPrecio(),
                    p.getImagenUrl(),
                    p.getDestacado(),
                    p.getCategoria().getNombre(),
                    p.getSexo()
            ));
        }
        return lista;
    }

    // POST /api/admin/productos
    // Crear un nuevo producto
    public ProductoResumenDto crear(ProductoCrearDto dto) {

        validar(dto, null);

        // Obtener la categoria del producto
        Categoria categoria = obtenerCategoria(dto.getCategoriaId());

        // Crear el producto
        Producto producto = new Producto(
                idGenerada++,
                dto.getSku().toUpperCase().trim(),
                dto.getNombre(),
                dto.getDescripcion(),
                dto.getPrecio(),
                dto.getStock(),
                dto.getImagenUrl(),
                dto.getDestacado(),
                LocalDate.now(),
                categoria,
                dto.getSexo(),
                true,
                dto.getTalla(),
                dto.getColor()
        );

        // Guardar el producto
        productos.add(producto);

        // Devolver el DTO de resumen
        return new ProductoResumenDto(
                producto.getId(),
                producto.getNombre(),
                producto.getPrecio(),
                producto.getImagenUrl(),
                producto.getDestacado(),
                producto.getCategoria().getNombre(),
                producto.getSexo()
        );
    }

    // PUT /api/admin/productos/{id}
    // Modificar un producto
    public ProductoResumenDto modificar(Long id, ProductoCrearDto dto) {
        // Buscar el producto que queremos modificar
        Producto p = buscarEntidad(id);

        validar(dto, id);

        // Buscar la categoria
        Categoria categoria = obtenerCategoria(dto.getCategoriaId());

        // Modificar los datos del producto
        p.setSku(dto.getSku().toUpperCase().trim());
        p.setNombre(dto.getNombre());
        p.setDescripcion(dto.getDescripcion());
        p.setPrecio(dto.getPrecio());
        p.setStock(dto.getStock());
        p.setImagenUrl(dto.getImagenUrl());
        p.setDestacado(dto.getDestacado());
        p.setCategoria(categoria);
        p.setSexo(dto.getSexo());
        p.setTalla(dto.getTalla());
        p.setColor(dto.getColor());

        return new ProductoResumenDto(
                p.getId(),
                p.getNombre(),
                p.getPrecio(),
                p.getImagenUrl(),
                p.getDestacado(),
                p.getCategoria().getNombre(),
                p.getSexo()
        );
    }

    // DELETE /api/admin/productos/{id}
    // Retirar un producto del catalogo
    public void retirar(Long id) {
        //Buscar el producto
        Producto p = buscarEntidad(id);

        // Cambiar su estado a retirado
        p.setActivo(false);
    }

    // PUT /api/admin/productos/{id}/stock
    // Modificar el stock
    public ProductoResumenDto actualizarStock(Long id, StockDto dto) {
        // Buscar el producto
        Producto p = buscarEntidad(id);

        // Comprobar que el stock no sea negativo
        if (dto.getStock() == null) {
            throw new InvalidStockException("El incremento o decremento del stock no es valido");
        }

        if (p.getStock() + dto.getStock() < 0) {
            throw new InvalidStockException("El stock no puede quedar negativo");
        }
        p.setStock(p.getStock() + dto.getStock());

        return new ProductoResumenDto(
                p.getId(),
                p.getNombre(),
                p.getPrecio(),
                p.getImagenUrl(),
                p.getDestacado(),
                p.getCategoria().getNombre(),
                p.getSexo()
        );
    }

    // PUT /api/admin/productos/{id}/reactivar
    // Volver a activar un producto retirado
    public ProductoResumenDto reactivar(Long id) {
        // Buscar el producto
        Producto p = buscarEntidad(id);

        // Cambiar su estado a activo
        p.setActivo(true);

        return new ProductoResumenDto(
                p.getId(),
                p.getNombre(),
                p.getPrecio(),
                p.getImagenUrl(),
                p.getDestacado(),
                p.getCategoria().getNombre(),
                p.getSexo()
        );
    }

    // Ordenar productos segun el criterio y la direccion
    private Comparator<Producto> comparador(ProductoFiltroDto dto) {
        OrdenProducto orden;

        if (dto.getOrden() == null) {
            orden = OrdenProducto.NOMBRE;
        } else {
            orden = dto.getOrden();
        }

        Comparator<Producto> c;

        if (orden == OrdenProducto.NOMBRE) {
            c = Comparator.comparing(
                    (Producto p) -> p.getNombre(),
                    String.CASE_INSENSITIVE_ORDER
            );
        } else if (orden == OrdenProducto.PRECIO) {
            c = Comparator.comparing(
                    (Producto p) -> p.getPrecio()
            );
        } else {
            c = Comparator.comparing(
                    (Producto p) -> p.getFechaAlta()
            );
        }

        if (dto.getDireccion() == DireccionOrden.DESC) {
            c = c.reversed();
        }

        return c;
    }

    // GET /api/productos/sku/{sku}
    public ProductoDetalleDto consultarPorSku(String sku) {
        return productos.stream().filter(p -> p.getSku().equalsIgnoreCase(sku) && p.getActivo() == true)
                .findFirst().map(p -> new ProductoDetalleDto(
                        p.getId(),
                        p.getNombre(),
                        p.getDescripcion(),
                        p.getPrecio(),
                        p.getStock(),
                        p.getImagenUrl(),
                        p.getCategoria().getNombre(),
                        p.getSexo(),
                        p.getTalla(),
                        p.getColor()
                ))
                .orElseThrow(() -> new ResourceNotFoundException("No existe ningún producto con ese SKU"));
    }

    // GET /api/admin/productos/stock-bajo
    public List<ProductoDetalleDto> stockBajo(int umbral) {
        return productos.stream().filter(p -> p.getStock() <= umbral)
                .map(p -> new ProductoDetalleDto(
                        p.getId(),
                        p.getNombre(),
                        p.getDescripcion(),
                        p.getPrecio(),
                        p.getStock(),
                        p.getImagenUrl(),
                        p.getCategoria().getNombre(),
                        p.getSexo(),
                        p.getTalla(),
                        p.getColor()
                )).toList();
    }

    // GET /api/productos
    public List<ProductoResumenDto> listar(ProductoFiltroDto filtros) {
        // El precio mínimo no puede ser mayor que el máximo
        if (filtros.getPrecioMin() != null && filtros.getPrecioMax() != null
                && filtros.getPrecioMin().compareTo(filtros.getPrecioMax()) > 0) {
            throw new BadRequestException("El precio mínimo no puede ser mayor que el máximo");
        }

        return productos.stream()
                .filter(p -> cumpleFiltros(p, filtros))
                .sorted(comparador(filtros))
                .map(p -> convertirAResumen(p))
                .toList();
    }

    // Devuelve true si el producto cumple todos los filtros que se han indicado
    private boolean cumpleFiltros(Producto p, ProductoFiltroDto f) {
        if (!p.getActivo()) {
            return false;
        }
        if (f.getCategoriaId() != null && !p.getCategoria().getId().equals(f.getCategoriaId())) {
            return false;
        }
        if (f.getPrecioMin() != null && p.getPrecio().compareTo(f.getPrecioMin()) < 0) {
            return false;
        }
        if (f.getPrecioMax() != null && p.getPrecio().compareTo(f.getPrecioMax()) > 0) {
            return false;
        }
        if (Boolean.TRUE.equals(f.getSoloDisponibles()) && p.getStock() <= 0) {
            return false;
        }
        if (f.getSexo() != null && p.getSexo() != f.getSexo()) {
            return false;
        }
        if (f.getQ() != null && !f.getQ().isBlank()) {
            String texto = normalizar(f.getQ());
            boolean enNombre = normalizar(p.getNombre()).contains(texto);
            boolean enDescripcion = normalizar(p.getDescripcion()).contains(texto);
            if (!enNombre && !enDescripcion) {
                return false;
            }
        }
        return true;
    }

    // Pasa a minúsculas y quita las tildes
    private String normalizar(String s) {
        return Normalizer.normalize(s, Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "")
                .toLowerCase();
    }

    // Convierte un producto en su DTO de resumen
    private ProductoResumenDto convertirAResumen(Producto p) {
        return new ProductoResumenDto(
                p.getId(),
                p.getNombre(),
                p.getPrecio(),
                p.getImagenUrl(),
                p.getDestacado(),
                p.getCategoria().getNombre(),
                p.getSexo());
    }

    // GET /api/categorias/{id}/productos
    public List<ProductoResumenDto> listarPorCategoria(Long categoriaId) {
        categoriaService.buscarEntidad(categoriaId); // lanza 404 si la categoría no existe

        ProductoFiltroDto filtros = new ProductoFiltroDto();
        filtros.setCategoriaId(categoriaId);
        return listar(filtros);
    }
}
