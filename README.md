# ElectroMove Charging Platform

## Overview

ElectroMove Charging Platform is a REST API built with Java 27, Spring Boot 4.2.0 and Spring Data JPA (MySQL).
It lets a client list the charging stations of the ElectroMove network and register electric vehicle charging sessions.
When a session is registered, the requested energy is deducted from the station and the session becomes the station's
active session, all inside one transaction protected by optimistic locking.

The project follows Domain-Driven Design with one bounded context (`charging`) split into the layers
`domain`, `application`, `infrastructure` and `interfaces`, plus a `shared` kernel. It applies CQRS,
the Repository Adapter pattern, the `Result` type, domain events and i18n (English by default, Spanish with `Accept-Language: es`).

## Authorship

- **Private GitHub repository:** https://github.com/upc-pre-202602-1asi0730-8150/learning-center-platform-main
- **Author:** Tello Palacios, Fabrizio Rafael
- **Student code:** u202113310
- **Course:** Desarrollo de Aplicaciones Open Source (1ASI0729), NRC 7737
- **University:** Universidad Peruana de Ciencias Aplicadas (UPC)

## Application description

### Endpoints

| Method | URL | Description |
|--------|-----|-------------|
| GET | `/api/v1/charging-stations` | Lists the stations with their computed `stationStatus` and `activeSessionId`. |
| POST | `/api/v1/charging-sessions` | Registers a `PENDING` charging session and deducts the energy from the station. |

Swagger UI: `http://localhost:8080/swagger-ui.html`

### Business rules of `POST /api/v1/charging-sessions`

Errors are evaluated in this order and always answered as `{"status": <code>, "message": "<text>"}`:

1. `400` invalid data (plate, positive energy, at most two decimals, future date, malformed JSON).
2. `404` the station does not exist.
3. `409` the station is not eligible (`UNAVAILABLE`).
4. `422` the energy unit differs from the station unit (no conversion).
5. `422` the requested amount exceeds the available energy.
6. `409` also when a concurrent request modified the station first (optimistic locking).

After the session is saved, `ChargingSessionCreatedEvent` is handled synchronously in the same transaction:
it deducts the energy and sets the station's `activeSessionId`. If anything fails, both operations are rolled back.

### Configuration

Environment variables (defaults in parentheses): `DATABASE_HOST` (localhost), `DATABASE_PORT` (3306),
`DATABASE_NAME` (electromove_charging_os), `DATABASE_USER` (root), `DATABASE_PASSWORD` (root), `PORT` (8080).
The schema is created on startup (`createDatabaseIfNotExist=true`) and four stations are seeded when the table is empty.

### Run

```bash
mvn clean package
java -jar target/eb7737u202113310-1.0.0.jar
```
