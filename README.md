# Microservicio de Productos

Microservicio Spring Boot para la gestion del catalogo de productos del e-commerce.

## Tecnologias
- Java 17, Spring Boot 3.1, Spring Data JPA, PostgreSQL, JaCoCo

## Requisitos
- Java 17+, Maven 3.8+, PostgreSQL 14+

## Configuracion
Crear base de datos:
```sql
CREATE DATABASE ecommerce_productos;
```
Configurar `src/main/resources/application.properties` con credenciales.

## Ejecucion
```bash
mvn clean install
mvn spring-boot:run
```
Servidor: http://localhost:8081
Swagger UI: http://localhost:8081/swagger-ui.html

## Pruebas
```bash
mvn test                    # Ejecutar tests
mvn test jacoco:report      # Con reporte de cobertura
```
Reporte: `target/site/jacoco/index.html`

## Endpoints principales
| Metodo | URL | Descripcion |
|--------|-----|-------------|
| GET | /api/productos | Listar todos |
| GET | /api/productos/{id} | Obtener por ID |
| POST | /api/productos | Crear producto |
| PUT | /api/productos/{id} | Actualizar |
| DELETE | /api/productos/{id} | Eliminar |
