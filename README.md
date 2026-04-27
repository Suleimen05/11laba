# Car Rental Lab

Spring Boot laboratory project for a simple car rental system.

## Implemented criteria

- 5 entities: `Customer`, `CustomerProfile`, `Branch`, `Car`, `Rental`
- Relations:
  - `Customer` -> `CustomerProfile` (`One-to-One`)
  - `Branch` -> `Car` (`One-to-Many`)
  - `Customer` -> `Rental` (`One-to-Many`)
  - `Car` -> `Rental` (`One-to-Many`)
- Layered architecture: controller, service, repository, DTO
- CRUD REST API with proper HTTP methods
- Validation with `@Valid`
- Global exception handling with JSON response
- Logging for create, update, delete, and errors
- Service layer tests with JUnit and Mockito
- PostgreSQL + Spring Data JPA
- Dockerfile with multi-stage build
- `docker-compose.yml` for app + database
- Environment variables for DB config
- Health check: `/actuator/health`

## Main endpoints

- `GET/POST /api/branches`
- `GET/PUT/DELETE /api/branches/{id}`
- `GET/POST /api/cars`
- `GET/PUT/DELETE /api/cars/{id}`
- `GET/POST /api/customers`
- `GET/PUT/DELETE /api/customers/{id}`
- `GET/POST /api/profiles`
- `GET/PUT/DELETE /api/profiles/{id}`
- `GET/POST /api/rentals`
- `GET/PUT/DELETE /api/rentals/{id}`

## Run locally

```bash
docker compose up --build
```

Application:

- `http://localhost:8080`
- `http://localhost:8080/actuator/health`

## Docker optimization note

Without optimization, a single-stage image usually contains Maven, sources, caches, and the final jar, so it is much larger.

With the multi-stage build in this project:

- stage 1 builds the jar using Maven
- stage 2 copies only the final jar into a lightweight JRE image

To compare image sizes on your machine:

```bash
docker images
```

The optimized runtime image should be noticeably smaller than a single-stage Maven-based image.
