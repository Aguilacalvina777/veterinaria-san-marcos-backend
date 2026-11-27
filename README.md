# 🐾 Veterinaria San Marcos — Backend API REST

**DSY1104 · Desarrollo Fullstack II · EP3 · 2026-2**

Backend Spring Boot para el sistema de gestión de la Veterinaria San Marcos (Forma A).

## Requisitos

- Java JDK 21
- Maven 3.9+
- MariaDB/MySQL (XAMPP) en puerto 3306, o perfil H2

## Ejecución

```bash
# Con MySQL/MariaDB (XAMPP)
mvn clean spring-boot:run

# Con H2 (en memoria, sin XAMPP)
mvn spring-boot:run -Dspring-boot.run.profiles=h2
```

Accesible en **http://localhost:8080**

Swagger UI: **http://localhost:8080/swagger-ui.html**

## Credenciales demo

| Usuario | Contraseña | Rol |
|---|---|---|
| `admin` | `Admin123!` | ADMIN |
| `recep` | `Recep123!` | RECEPCIONISTA |
| `cliente` | `Cliente123!` | CLIENTE |

## Tests

```bash
mvn test
# 8 tests (AuthMeSecurityTest + SecurityFlowTest)
```

## Tecnologías

- Spring Boot 3.3.5, Java 21
- Spring Security + JWT (JJWT 0.12.6)
- Spring Data JPA + Hibernate
- MySQL Connector + H2
- Springdoc OpenAPI 2.6.0
