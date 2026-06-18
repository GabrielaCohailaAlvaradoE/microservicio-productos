# Microservicio Productos

Proyecto REST con Spring Boot 3, Java 17, Maven y MySQL 8.

## Incluye

- Arquitectura por paquetes: `model`, `repository`, `service`, `controller`, `exception`.
- Entidad `Producto` con validaciones, descripcion opcional y fechaCreacion con `@PrePersist`.
- Repositorio `ProductoRepository` con consultas por nombre, activos y JPQL.
- Servicio `ProductoService` con CRUD, busqueda, actualizacion, descuento y paginacion.
- Controlador REST `ProductoController` en `/api/productos`.
- Excepcion `ProductoNoEncontradoException`.
- `@RestControllerAdvice` para devolver HTTP 404 cuando no existe un producto.
- Entidad `Categoria` con relacion `@ManyToOne` en `Producto`.
- Dos pruebas con `@SpringBootTest`.

## Antes de ejecutar

Crear manualmente la base de datos `db_productos` en MySQL y configurar la contraseña en `application.properties`.
