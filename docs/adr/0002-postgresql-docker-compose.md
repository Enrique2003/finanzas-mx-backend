# ADR 0002 · PostgreSQL 17 en Docker Compose y Testcontainers

- **Fecha:** 2026-12-17
- **Estado:** Aceptada

## Contexto
Necesitamos una base de datos relacional para desarrollo y pruebas, sin instalar
PostgreSQL directamente en Windows y con la misma versión en todos los entornos.

## Decisión
- PostgreSQL 17 (imagen fija `postgres:17`, nunca `latest`).
- Desarrollo: `compose.yaml` levantado automáticamente por `spring-boot-docker-compose`.
- Pruebas: Testcontainers con `@ServiceConnection`, una base real y desechable por ejecución.
- El esquema lo gestiona Flyway; Hibernate solo valida (`ddl-auto=validate`).

## Consecuencias
- Docker Desktop debe estar corriendo para desarrollar y probar.
- Las pruebas usan el mismo motor que producción, sin H2 ni mocks de base de datos.
- Las credenciales de `compose.yaml` son solo locales; en producción irán en variables de entorno.
