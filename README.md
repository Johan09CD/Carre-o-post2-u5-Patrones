# Biblioteca API - Post Contenido 2

API REST desarrollada con Spring Boot aplicando DTOs, manejo global
de errores con @ControllerAdvice y documentación con Swagger/OpenAPI.

## Arquitectura

El proyecto está estructurado en 6 capas:
- **Entity (model):** Define la entidad `Libro` mapeada a la tabla `libros` en H2.
- **Repository:** Interfaz `LibroRepository` que extiende `JpaRepository`.
- **Service:** Clase `LibroService` con la lógica de negocio y validaciones.
- **DTO:** `LibroRequestDTO` (entrada) y `LibroResponseDTO` (salida).
- **Mapper:** Clase `LibroMapper` que convierte entre entidades y DTOs.
- **Exception:** `GlobalExceptionHandler` con manejo global de errores.

## Dependencias

- Spring Web
- Spring Data JPA
- H2 Database
- Lombok
- Validation
- SpringDoc OpenAPI (Swagger)

## Cómo ejecutar el proyecto

1. Clonar el repositorio: https://github.com/Johan09CD/Carre-o-post2-u5-Patrones
2. Abrir en IntelliJ IDEA como proyecto Maven
3. En la terminal ejecutar: `mvn spring-boot:run`
4. La app estará disponible en `http://localhost:8080`
5. Swagger UI en `http://localhost:8080/swagger-ui.html`
6. Consola H2 en `http://localhost:8080/h2-console`

## Endpoints disponibles

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | /api/v2/libros | Lista todos los libros |
| GET | /api/v2/libros/{id} | Obtiene un libro por ID |
| POST | /api/v2/libros | Crea un nuevo libro |
| DELETE | /api/v2/libros/{id} | Elimina un libro |

## Evidencia de Endpoints

### 1. Swagger UI
![Swagger UI](img/SwaggerUI.png)

### 2. Crear libro - POST 201
![Crear Libro](img/CrearLibro.png)

### 3. ISBN duplicado - POST 400
![ISBN Duplicado](img/ISBNDuplicado.png)

### 4. Libro inexistente - GET 404
![Libro No Encontrado](img/LibroNoEncontrado.png)

### 5. Validación vacía - POST 400
![Validacion Vacia](img/ValidacionVacia.png)