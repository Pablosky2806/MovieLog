# MovieLog API

Una API REST personal para gestionar películas y series con integración con la API de OMDB.

## 🚀 Tecnologías

- **Java 21**
- **Spring Boot 3.3.0**
- **Spring Data JPA + Hibernate**
- **MySQL 8**
- **Maven**
- **Docker & Docker Compose**

## 📋 Características

- Buscar películas en OMDB sin guardarlas
- Añadir películas a tu lista personal
- Ver todas tus películas (con filtros por estado)
- Actualizar estado, rating y notas de películas
- Eliminar películas de tu lista
- Obtener estadísticas de tu colección

## 🏗️ Arquitectura

```
Controller → Service → Repository
     ↓
OmdbClient (API externa)
     ↓
GlobalExceptionHandler (manejo de errores)
```

## 🛠️ Instalación y Ejecución

### Requisitos previos
- Docker Desktop instalado y ejecutándose

### Pasos para ejecutar

1. **Clonar el repositorio**
   ```bash
   git clone https://github.com/Pablosky2806/MovieLog.git
   cd MovieLog
   ```

2. **Levantar la aplicación con Docker Compose**
   ```bash
   docker-compose up -d
   ```

3. **Verificar que está funcionando**
   ```bash
   docker ps
   ```
   Deberías ver dos contenedores:
   - `movielog-mysql` (MySQL en puerto 3307)
   - `movielog-app` (API en puerto 8081)

4. **Ver logs de la aplicación**
   ```bash
   docker logs movielog-app
   ```

### Comandos útiles

```bash
# Detener la aplicación
docker-compose down

# Iniciar la aplicación
docker-compose up -d

# Ver logs en tiempo real
docker logs -f movielog-app

# Reiniciar la aplicación
docker-compose restart
```

## 📡 Endpoints de la API

La API está disponible en: `http://localhost:8081`

### 1. Buscar películas en OMDB
```bash
GET /api/movies/search?title=inception
```
Devuelve resultados de búsqueda de OMDB sin guardar en tu lista.

### 2. Crear película en tu lista
```bash
POST /api/movies
Content-Type: application/json

{
  "imdbId": "tt1375666",
  "status": "WANT_TO_WATCH"
}
```
- `imdbId`: ID de IMDB (obligatorio)
- `status`: WANT_TO_WATCH, WATCHING, COMPLETED (opcional, por defecto WANT_TO_WATCH)

### 3. Obtener todas tus películas
```bash
GET /api/movies
```
Opcionalmente filtrar por estado:
```bash
GET /api/movies?status=WANT_TO_WATCH
```

### 4. Obtener una película específica
```bash
GET /api/movies/{id}
```

### 5. Actualizar una película
```bash
PATCH /api/movies/{id}
Content-Type: application/json

{
  "status": "COMPLETED",
  "userRating": 9,
  "userNotes": "Amazing movie!"
}
```
- `status`: WANT_TO_WATCH, WATCHING, COMPLETED
- `userRating`: 1-10
- `userNotes`: Notas personales

### 6. Eliminar una película
```bash
DELETE /api/movies/{id}
```

### 7. Obtener estadísticas
```bash
GET /api/movies/stats
```
Devuelve:
- Total de películas
- Rating promedio
- Cantidad por estado (WANT_TO_WATCH, WATCHING, COMPLETED)

## 📊 Ejemplos de uso

### Buscar películas
```bash
curl "http://localhost:8081/api/movies/search?title=inception"
```

### Añadir película
```bash
curl -X POST http://localhost:8081/api/movies \
  -H "Content-Type: application/json" \
  -d '{"imdbId":"tt1375666","status":"WANT_TO_WATCH"}'
```

### Ver todas las películas
```bash
curl http://localhost:8081/api/movies
```

### Ver estadísticas
```bash
curl http://localhost:8081/api/movies/stats
```

### Actualizar película
```bash
curl -X PATCH http://localhost:8081/api/movies/1 \
  -H "Content-Type: application/json" \
  -d '{"status":"COMPLETED","userRating":9,"userNotes":"Amazing!"}'
```

## 🗄️ Base de datos

- **Motor**: MySQL 8
- **Puerto**: 3307 (para evitar conflictos con otros servicios)
- **Nombre de la base de datos**: movielog
- **Usuario**: movielog_user
- **Contraseña**: movielog_password

La tabla `movie_entries` se crea automáticamente con Hibernate (ddl-auto=update).

## 🔧 Configuración

La configuración se encuentra en `src/main/resources/application.properties`:

```properties
# Application
spring.application.name=movielog
server.port=8080

# MySQL
spring.datasource.url=jdbc:mysql://localhost:3307/movielog
spring.datasource.username=movielog_user
spring.datasource.password=movielog_password

# OMDB API
omdb.api.url=http://www.omdbapi.com
omdb.api.key=146e4a11
```

## 📁 Estructura del proyecto

```
MovieLog/
├── src/main/java/com/movielog/
│   ├── MovieLogApplication.java        # Clase principal
│   ├── client/                         # Cliente OMDB
│   │   ├── OmdbClient.java
│   │   └── dto/
│   ├── config/                         # Configuración
│   │   └── RestTemplateConfig.java
│   ├── controller/                     # Controladores REST
│   │   └── MovieController.java
│   ├── dto/                            # DTOs de la API
│   ├── exception/                      # Manejo de errores
│   │   ├── GlobalExceptionHandler.java
│   │   └── ErrorResponse.java
│   ├── model/                          # Entidades JPA
│   │   ├── MovieEntry.java
│   │   └── WatchStatus.java
│   ├── repository/                     # Repositorios
│   │   └── MovieRepository.java
│   └── service/                        # Lógica de negocio
│       └── MovieService.java
├── src/main/resources/
│   └── application.properties
├── Dockerfile
├── docker-compose.yml
└── pom.xml
```

## 🐛 Manejo de errores

La API devuelve respuestas de error consistentes:

```json
{
  "status": 400,
  "error": "Bad Request",
  "message": "Movie not found in OMDB: invalid_id",
  "timestamp": "2026-07-16T16:30:00"
}
```

Códigos HTTP:
- `200 OK`: Operación exitosa
- `201 CREATED`: Recurso creado
- `204 NO CONTENT`: Recurso eliminado
- `400 BAD REQUEST`: Error de validación o lógica
- `500 INTERNAL SERVER ERROR`: Error inesperado

## 📝 Versiones

- **v1.0.0**: Release inicial con todas las funcionalidades completas

## 👤 Autor

Pablo Contreras López

## 📄 Licencia

Este proyecto es de carácter educativo y personal.
