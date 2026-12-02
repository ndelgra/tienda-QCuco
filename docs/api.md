
# Documentación de la API QCuco

En este documento se recogen todos los endpoints de la API REST de QCuco.

## Endpoints

<table>
    <thead>
        <tr>
            <th>Método</th>
            <th>Ruta</th>
            <th>Descripción</th>
            <th>Respuestas</th>
        </tr>
    </thead>
    <tbody>
        <tr>
            <th colspan="4">Categorías</th>
        </tr>
        <tr>
            <td>GET</td>
            <td>/api/categorias</td>
            <td>Listar categorías</td>
            <td>200</td>
        </tr>
        <tr>
            <td>GET</td>
            <td>/api/categorias/{id}</td>
            <td>Consultar una categoría</td>
            <td>200, 404</td>
        </tr>
        <tr>
            <td>GET</td>
            <td>/api/admin/categorias</td>
            <td>Listar categorías (administración)</td>
            <td>200</td>
        </tr>
        <tr>
            <td>POST</td>
            <td>/api/admin/categorias</td>
            <td>Crear una categoría</td>
            <td>201, 409</td>
        </tr>
        <tr>
            <td>PUT</td>
            <td>/api/admin/categorias/{id}</td>
            <td>Modificar una categoría</td>
            <td>200, 404, 409</td>
        </tr>
        <tr>
            <td>DELETE</td>
            <td>/api/admin/categorias/{id}</td>
            <td>Eliminar una categoría sin productos</td>
            <td>204, 404, 409</td>
        </tr>
        <tr>
            <th colspan="4">Productos</th>
        </tr>
        <tr>
            <td>GET</td>
            <td>/api/productos/{id}</td>
            <td>Detalle de un producto activo</td>
            <td>200, 404</td>
        </tr>
        <tr>
            <td>GET</td>
            <td>/api/productos/destacados</td>
            <td>Productos activos destacados</td>
            <td>200</td>
        </tr>
        <tr>
            <td>GET</td>
            <td>/api/admin/productos</td>
            <td>Listar todos los productos, incluidos los retirados</td>
            <td>200</td>
        </tr>
        <tr>
            <td>POST</td>
            <td>/api/admin/productos</td>
            <td>Crear un producto</td>
            <td>201, 400, 409</td>
        </tr>
        <tr>
            <td>PUT</td>
            <td>/api/admin/productos/{id}</td>
            <td>Modificar un producto</td>
            <td>200, 400, 404, 409</td>
        </tr>
        <tr>
            <td>DELETE</td>
            <td>/api/admin/productos/{id}</td>
            <td>Retirar un producto del catálogo</td>
            <td>204, 404</td>
        </tr>
        <tr>
            <td>PUT</td>
            <td>/api/admin/productos/{id}/stock</td>
            <td>Sumar o restar stock</td>
            <td>200, 404, 409</td>
        </tr>
        <tr>
            <td>PUT</td>
            <td>/api/admin/productos/{id}/reactivar</td>
            <td>Volver a activar un producto retirado</td>
            <td>200, 404</td>
        </tr>
        <tr>
            <th colspan="4">Búsqueda, filtros y ordenación</th>
        </tr>
        <tr>
            <td>GET</td>
            <td>/api/productos</td>
            <td>Listar productos aplicando filtros y ordenación opcionales</td>
            <td>200, 400</td>
        </tr>
        <tr>
            <td>GET</td>
            <td>/api/categorias/{id}/productos</td>
            <td>Listar los productos de una categoría</td>
            <td>200, 404</td>
        </tr>
        <tr>
            <td>GET</td>
            <td>/api/productos/sku/{sku}</td>
            <td>Consultar un producto por su SKU</td>
            <td>200, 404</td>
        </tr>
        <tr>
            <td>GET</td>
            <td>/api/admin/productos/stock-bajo?umbral=5</td>
            <td>Listar productos con stock igual o inferior al umbral indicado</td>
            <td>200</td>
        </tr>
        <tr>
            <th colspan="4">Usuarios</th>
        </tr>
        <tr>
            <td>GET</td>
            <td>/api/usuarios/me</td>
            <td>Datos del usuario autenticado y su rol</td>
            <td>200</td>
        </tr>
        <tr>
            <td>PUT</td>
            <td>/api/usuarios/me</td>
            <td>Modificar el nombre y la dirección de envío</td>
            <td>200</td>
        </tr>
        <tr>
            <td>GET</td>
            <td>/api/admin/usuarios</td>
            <td>Listar usuarios</td>
            <td>200</td>
        </tr>
        <tr>
            <td>PUT</td>
            <td>/api/admin/usuarios/{id}/rol</td>
            <td>Cambiar el rol de un usuario</td>
            <td>200, 404</td>
        </tr>
        <tr>
            <th colspan="4">Carrito</th>
        </tr>
        <tr>
            <td>GET</td>
            <td>/api/carrito</td>
            <td>Ver el carrito: líneas, número de artículos, subtotal, gastos de envío, total, importe que falta para el envío gratuito y avisos</td>
            <td>200</td>
        </tr>
        <tr>
            <td>POST</td>
            <td>/api/carrito/lineas</td>
            <td>Añadir un producto; si ya existe, suma la cantidad</td>
            <td>200, 400, 404, 409</td>
        </tr>
        <tr>
            <td>PUT</td>
            <td>/api/carrito/lineas/{productoId}</td>
            <td>Cambiar la cantidad de una línea</td>
            <td>200, 400, 404, 409</td>
        </tr>
        <tr>
            <td>DELETE</td>
            <td>/api/carrito/lineas/{productoId}</td>
            <td>Quitar una línea</td>
            <td>200, 404</td>
        </tr>
        <tr>
            <td>DELETE</td>
            <td>/api/carrito</td>
            <td>Vaciar el carrito</td>
            <td>204</td>
        </tr>
        <tr>
            <th colspan="4">Pedidos</th>
        </tr>
        <tr>
            <td>POST</td>
            <td>/api/pedidos</td>
            <td>Confirmar el carrito (dirección del cuerpo o del perfil)</td>
            <td>201, 400, 409</td>
        </tr>
        <tr>
            <td>GET</td>
            <td>/api/pedidos?estado=</td>
            <td>Consultar mis pedidos, con filtro opcional por estado</td>
            <td>200</td>
        </tr>
        <tr>
            <td>GET</td>
            <td>/api/pedidos/{id}</td>
            <td>Consultar el detalle de uno de mis pedidos</td>
            <td>200, 404</td>
        </tr>
        <tr>
            <td>PUT</td>
            <td>/api/pedidos/{id}/cancelar</td>
            <td>Cancelar uno de mis pedidos</td>
            <td>200, 404, 409</td>
        </tr>
        <tr>
            <td>GET</td>
            <td>/api/admin/pedidos?estado=&amp;desde=&amp;hasta=&amp;email=</td>
            <td>Consultar todos los pedidos, filtrando por estado, fechas y correo del cliente</td>
            <td>200</td>
        </tr>
        <tr>
            <td>GET</td>
            <td>/api/admin/pedidos/{id}</td>
            <td>Consultar el detalle de cualquier pedido</td>
            <td>200, 404</td>
        </tr>
        <tr>
            <td>PUT</td>
            <td>/api/admin/pedidos/{id}/estado</td>
            <td>Cambiar el estado de un pedido</td>
            <td>200, 400, 404, 409</td>
        </tr>
    </tbody>
</table>
