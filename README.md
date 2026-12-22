# Sistema de Gestión Hotelera - Taller 2

Aplicación Spring Boot con JPA, MySQL, Thymeleaf, API REST y generación de reporte PDF.

## Requisitos
- Java 17 o superior
- Maven
- MySQL 8
- IntelliJ IDEA (recomendado)

## Configuración
1. Abre el proyecto en IntelliJ como proyecto Maven.
2. Abre `src/main/resources/application.properties`.
3. Cambia `spring.datasource.password=CAMBIA_TU_CLAVE` por la contraseña de tu MySQL.
4. Ejecuta `HotelGestionApplication`.

La base `hotel_db` y las tablas se generan automáticamente gracias a `createDatabaseIfNotExist=true` y `ddl-auto=update`.

## Interfaz
- Inicio: http://localhost:8080/
- Reporte PDF: http://localhost:8080/reportes/reservas.pdf

## API REST (CRUD)
Cada recurso dispone de GET, GET por ID, POST, PUT y DELETE:
- `/api/huespedes`
- `/api/perfiles`
- `/api/habitaciones`
- `/api/servicios`
- `/api/reservas`

Para POST y PUT enviar JSON con `Content-Type: application/json`. En relaciones, enviar objetos relacionados con su `id` existente, por ejemplo:
`{"nombres":"Ana","apellidos":"Lopez","correo":"ana@email.com","perfil":{"id":1}}`

Para crear una reserva:
`{"fechaEntrada":"2026-12-22","fechaSalida":"2026-12-24","estado":"CONFIRMADA","huesped":{"id":1},"habitacion":{"id":1},"servicios":[{"id":1}]}`

## Relaciones JPA
- Huésped - Perfil: 1:1.
- Huésped - Reserva: 1:N.
- Habitación - Reserva: 1:N.
- Reserva - Servicio: N:M (tabla intermedia `reservas_servicios`).

## Reporte
`/reportes/reservas.pdf` genera un PDF que combina datos de Reserva, Huésped y Habitación.
