# QCuco

## Descripción del proyecto
QCuco es una tienda online dedicada a la venta de ropa infantil, para bebés y niños pequeños, ofreciendo diferentes prendas adaptadas a las diferentes etapas de crecimiento y necesidades de los más pequeños.
La tienda permite a los clientes explorar el catalogo organizado por categorias, consultar las características de cada producto y encontrar prendas según sus preferencias. Además, facilita el proceso de compra con funcionalidades como la gestión del carrito y la realización y seguimiento de pedidos.
El objetivo de QCuco es ofrecer una experiencia de compra sencilla, comoda e intuitiva, permitiendo a las familias encontrar facilmente ropa infantil.

## Integrantes del proyecto
- **Persona A:** Nuria Delgado
- **Persona B:** Nuria González

## Ramas de Git
- **Rama de Nuria Delgado:** ndelgado
- **Rama de Nuria González:** ngonzalez

## Correspondencia de clases
En nuestro proyecto mantendremos los nombres originales de las clases genéricas definidas en el enunciado, ya que consideramos que son claros y descriptivos.
<table>
    <tr>
      <th>Clase</th>
      <th>Descripción</th>
    </tr>
    <tr>
      <td>Categoria</td>
      <td>Representa las categorías en las que se organizan los productos.</td>
    </tr>
    <tr>
      <td>Producto</td>
      <td>Contiene la información de cada prenda de la tienda.</td>
    </tr>
    <tr>
      <td>Usuario</td>
      <td>Representa a los usuarios registrados en la tienda.</td>
    </tr>
    <tr>
      <td>Carrito</td>
      <td>Almacena los productos que un usuario desea comprar.</td>
    </tr>
    <tr>
      <td>LineaCarrito</td>
      <td>Representa cada producto y su cantidad dentro del carrito.</td>
    </tr>
    <tr>
      <td>Pedido</td>
      <td>Contiene la información de una compra realizada.</td>
    </tr>
    <tr>
      <td>LineaPedido</td>
      <td>Representa cada producto incluido en un pedido.</td>
    </tr>
</table>


### Enums adicionales
Además de los enums obligatorios, hemos añadido el enum "Sexo" para así clasificar los productos según si están destinados a niño, niña o unisex, facilitando así la organización y filtrado de la tienda.

<table>
    <tr>
        <th>Enum</th>
        <th>Valores</th>
        <th>Descripción</th>
    </tr>
    <tr>
        <td>Rol</td>
        <td>CLIENTE, ADMIN</td>
        <td>Identifica el tipo de usuario.</td>
    </tr>
    <tr>
        <td>EstadoPedido</td>
        <td>PENDIENTE, PAGADO, ENVIADO, ENTREGADO, CANCELADO</td>
        <td>Indica el estado en el que se encuentra un pedido.</td>
    </tr>
    <tr>
        <td>Sexo</td>
        <td>NINIO, NINIA, UNISEX</td>
        <td>Permite clasificar los productos según su público destinatario.</td>
    </tr>
    <tr>
        <td>DireccionOrden</td>
        <td>ASC, DESC</td>
        <td>Indica el sentido de ordenación de los productos.</td>
    </tr>
    <tr>
        <td>OrdenProducto</td>
        <td>NOMBRE, PRECIO, NOVEDAD</td>
        <td>Indica el criterio utilizado para ordenar los productos.</td>
    </tr>
</table>

## Tecnologías utilizadas
El proyecto QCuco utiliza las siguientes tecnologías:
- **Java 21:** lenguaje de programación utilizado para desarrollar la aplicación.
- **Spring Boot 4.1.2:** framework utilizado para crear y configurar la aplicación.
- **Maven:** herramienta de gestión de dependencias y construcción del proyecto.
- **Spring Web MVC:** dependencia utilizada para desarrollar la API REST.
- **Spring Boot Test:** dependencia utilizada para realizar pruebas de la aplicación.

## Cómo arrancar el proyecto
1. Abrir el proyecto QCuco desde Intellij IDEA
2. Esperar a que Maven descargue y configure dependencias
3. Localizar la clase TiendaApplication.java. 
4. Ejecutar la aplicación mediante el botón verde de IntelliJ IDEA. 
5. Comprobar que la aplicación se ha iniciado correctamente en la consola.

## Configuración
La configuración de la aplicación se encuentra en src/main/resources/application.properties.

Actualmente incluye:
- spring.application.name=QCuco: nombre de la aplicación.
- server.error.include-message=always: permite mostrar el mensaje de error en las respuestas de la API.

### Usuarios de prueba
<table>
    <tr>
        <th>Rol</th>
        <th>Correo</th>
        <th>Contraseña</th>
    </tr>
    <tr>
        <td>CLIENTE</td>
        <td>cliente@prueba.com</td>
        <td>Cliente123!</td>
    </tr>
    <tr>
        <td>CLIENTE</td>
        <td>cliente2@prueba.com</td>
        <td>prueba</td>
    </tr>
    <tr>
        <td>ADMIN</td>
        <td>admin@prueba.com</td>
        <td>admin123</td>
    </tr>
</table>

Son cuentas creadas solo para probar la API, sin datos reales.

## Autenticación y roles
La autenticación se hace con Firebase Authentication: el cliente envía el ID token en `Authorization: Bearer <token>` y el backend lo verifica con Firebase Admin SDK.
- Sin token, o con un token no válido o caducado: **401**.
- Un cliente en cualquier ruta `/api/admin/**`: **403**.
- La primera vez que un usuario accede se crea su `Usuario` con rol `CLIENTE`.
- Los administradores se definen en `application.properties` con `tienda.admins` (varios correos separados por comas). Quien tenga uno de esos correos se crea como `ADMIN` en su primer acceso. Después, un administrador puede cambiar el rol de cualquier usuario con `PUT /api/admin/usuarios/{id}/rol`.
- La identidad se obtiene siempre del token verificado, nunca de un id enviado por el cliente. El resto del código la consulta mediante `UsuarioActualService`.

### Credenciales privadas
Las credenciales de Firebase no se suben al repositorio. Para ejecutar el proyecto en local:
1. Conseguir el JSON de la cuenta de servicio de Firebase (Project settings, Service accounts).
2. Copiar `application-example.properties` como `application-local.properties`, en la misma carpeta. Está ignorado por Git.
3. Poner en `firebase.credentials.path` la ruta al JSON, usando `/` en lugar de `\`.

## Uso de la colección de Postman
Para probar los endpoints de la API, se incluye una colección de Postman en la carpeta postman/.

### Importar la colección
1. Abrir Postman
2. Pulsar Import
3. Seleccionar el archivo de la colección situado en la carpeta postman/

### Configurar el entorno
Crear un entorno en Postman con las siguientes variables: 

<table>
    <thead>
        <tr>
            <th>Variable</th>
            <th>Descripción</th>
        </tr>
    </thead>
    <tbody>
        <tr>
            <td>baseUrl</td>
            <td>URL base del backend.</td>
        </tr>
        <tr>
            <td>apiKey</td>
            <td>API Key de Firebase.</td>
        </tr>
        <tr>
            <td>emailCliente</td>
            <td>Correo del usuario cliente de prueba.</td>
        </tr>
        <tr>
            <td>passwordCliente</td>
            <td>Contraseña del usuario cliente de prueba.</td>
        </tr>
        <tr>
            <td>emailAdmin</td>
            <td>Correo del usuario administrador de prueba.</td>
        </tr>
        <tr>
            <td>passwordAdmin</td>
            <td>Contraseña del usuario administrador de prueba.</td>
        </tr>
    </tbody>
</table>

Los tokens de autenticación se rellenan automáticamente al ejecutar las peticiones de login.

### Orden de ejecución
Para utilizar correctamente la colección, seguir este orden:
1. Ejecutar el login del cliente
2. Ejecutar el login del administrador
3. Ejecutar el resto de peticiones de la colección
Es necesario ejecutar primero ambos logins para que se generen los tokens de autenticación que utilizarán las demás peticiones. 

## Base de datos
1. Arrancar MySQL/MariaDB desde el panel de XAMPP.
2. Crear una base de datos vacía llamada `tienda` en phpMyAdmin.
3. Copiar `application-example.properties` a `application.properties` y poner tu usuario y contraseña (por defecto: `root` sin contraseña).
4. Arrancar la aplicación. Hibernate crea las tablas.
