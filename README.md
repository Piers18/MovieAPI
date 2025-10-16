# Catálogo de Películas API

API REST para gestionar un catálogo de películas con Spring Boot 3, Java 17, JPA/Hibernate, PostgreSQL, JWT y Swagger (OpenAPI).

## Prerrequisitos

Asegúrate de tener instalado lo siguiente:

- Java 17 o superior
- Maven
- Docker y Docker Compose

## Configuración de la Base de Datos

La aplicación utiliza una base de datos PostgreSQL que se puede levantar fácilmente con Docker Compose.

1.  Abre una terminal en la raíz del proyecto.
2.  Ejecuta el siguiente comando para iniciar la base de datos en segundo plano:

    ```bash
    docker-compose up -d
    ```

La base de datos estará disponible en `localhost:5433`.

## Configuración de la Aplicación

El archivo `src/main/resources/application.properties` contiene la configuración de la aplicación. Por defecto, está configurada para conectarse a la base de datos Docker.

```properties
spring.datasource.url=jdbc:postgresql://localhost:5433/movie_catalog
spring.datasource.username=user
spring.datasource.password=password
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect
spring.jpa.properties.hibernate.format_sql=true

# Server
server.port=8080

# Logging
logging.level.org.springframework.security=DEBUG
logging.level.org.example=DEBUG

# Swagger
springdoc.api-docs.path=/v3/api-docs
springdoc.swagger-ui.path=/swagger-ui.html
```

## Compilación de la Aplicación

Para compilar el proyecto y descargar todas las dependencias, ejecuta el siguiente comando en la raíz del proyecto:

```bash
mvn clean compile
```

## Ejecución de la Aplicación

Puedes ejecutar la aplicación de dos maneras:

### 1. Desde tu IDE

Importa el proyecto como un proyecto de Maven en tu IDE (IntelliJ IDEA, Eclipse, etc.) y ejecuta la clase `Main`.

### 2. Desde la Línea de Comandos

Una vez que hayas compilado el proyecto, puedes ejecutarlo con el siguiente comando:

```bash
mvn spring-boot:run
```

La aplicación estará disponible en `http://localhost:8080`.

## Documentación de la API (Swagger UI)

Puedes acceder a la documentación de la API y probar los endpoints a través de Swagger UI en la siguiente URL:

`http://localhost:8080/swagger-ui/index.html`

## Endpoints de la API

### Autenticación

-   `POST /api/auth/login`: Autentica a un usuario y devuelve un token JWT.
-   `POST /api/auth/register`: Registra un nuevo usuario (rol por defecto USER si no se especifica).

### Películas

-   `GET /api/movies/search`: Busca películas con filtros opcionales (público).
-   `POST /api/movies/admin`: Crea una nueva película (solo para administradores).
-   `PUT /api/movies/admin/{id}`: Actualiza una película existente (solo para administradores).
-   `DELETE /api/movies/admin/{id}`: Elimina una película (solo para administradores).

### Calificaciones

-   `GET /api/ratings/my-ratings`: Obtiene todas las calificaciones del usuario autenticado.
-   `POST /api/ratings`: Califica una película.
-   `DELETE /api/ratings/{movieId}`: Elimina la calificación de una película.

### Categorías

-   `GET /api/categories`: Obtiene todas las categorías (público).
-   `GET /api/categories/{id}`: Obtiene una categoría por ID (público).
-   `POST /api/categories/admin`: Crea una nueva categoría (solo para administradores).
-   `PUT /api/categories/admin/{id}`: Actualiza una categoría (solo para administradores).
-   `DELETE /api/categories/admin/{id}`: Elimina una categoría (solo para administradores).

### Usuarios

-   `GET /api/users`: Obtiene todos los usuarios (solo para administradores).

## Autenticación (JWT)

Para acceder a los endpoints protegidos, primero debes obtener un token JWT.

1. Registra un usuario (o inserta un admin en la BD).
2. Llama a `POST /api/auth/login` con email y contraseña.
3. Copia el token JWT de la respuesta.
4. En Swagger UI, pulsa "Authorize" y usa `Bearer <token>`.

## Ejemplo de Uso (cURL)

### Registrar un usuario (admin)

```bash
curl -X POST "http://localhost:8080/api/auth/register" -H "Content-Type: application/json" -d '{
  "email": "admin@example.com",
  "password": "password",
  "role": "ADMIN"
}'
```

### Iniciar sesión

```bash
curl -X POST "http://localhost:8080/api/auth/login" -H "Content-Type: application/json" -d '{
  "email": "admin@example.com",
  "password": "password"
}'
```

### Crear una categoría (admin)

```bash
curl -X POST "http://localhost:8080/api/categories/admin" -H "Content-Type: application/json" -H "Authorization: Bearer <token>" -d '{
  "name": "Science Fiction"
}'
```

### Crear una película (admin)
## Notas Técnicas

- Seguridad: configuración basada en `SecurityFilterChain` con JWT. Endpoints públicos: `/api/auth/**`, `/swagger-ui/**`, `/v3/api-docs/**`, `/api/movies/search`, `/api/categories`.
- Filtro JWT: `JwtRequestFilter` valida y establece el contexto de seguridad.
- Serialización JSON: se añadió Jackson (`jackson-databind`) explícitamente para evitar 406 (Not Acceptable).
- Entidades JPA: incluyen constructor por defecto requerido por Hibernate.

## Troubleshooting

- Puerto 5432 ocupado: el `docker-compose.yml` expone PostgreSQL en `5433:5432`. Verifica `application.properties` usa 5433.
- Puerto 8080 en uso: cambia `server.port` o libera el puerto.
- 403 en endpoints públicos: revisa `SecurityConfig` y que el filtro JWT no bloquee públicos.
- 406 Not Acceptable: asegura que Jackson está presente y que los controladores devuelven objetos serializables.


```bash
curl -X POST "http://localhost:8080/api/movies/admin" -H "Content-Type: application/json" -H "Authorization: Bearer <token>" -d '{
  "name": "Inception",
  "releaseYear": 2010,
  "synopsis": "A thief who steals corporate secrets through the use of dream-sharing technology is given the inverse task of planting an idea into the mind of a C.E.O.",
  "categoryId": 1
}'
```
