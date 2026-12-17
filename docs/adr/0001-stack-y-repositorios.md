# ADR 0001 · Stack tecnológico y un repositorio por componente

- **Fecha:** 2026-12-17
- **Estado:** Aceptada

## Contexto
Finanzas MX tendrá backend, web, un microservicio de notificaciones y una app móvil.

## Decisión
- Backend en Java 21 + Spring Boot 4.2 con PostgreSQL 17.
- Frontend en Angular 22.
- Un repositorio Git por componente, en carpetas hermanas dentro de `C:\workspace`
  con el prefijo `finanzas-mx-`.

## Consecuencias
- Cada componente tiene su propio ciclo de versiones y pipeline de CI.
- El contrato entre componentes es la API REST, documentada con OpenAPI.
- Hay que coordinar los cambios de API entre repos (versionado de la API).
