# Finanzas MX · Backend

API REST de Finanzas MX: plataforma informativa de ahorro e inversión para México con datos oficiales (Banxico SIE, INEGI).

> Contenido educativo e informativo. No es asesoría financiera.

## Stack
- Java 21 (LTS) + Spring Boot 4.2 (Jakarta EE 11)
- PostgreSQL 17 + Flyway
- Maven, Docker Compose, GitHub Actions
- JUnit 5, Mockito, Testcontainers

## Repositorios del proyecto
| Carpeta | Contenido |
|---|---|
| `finanzas-mx-backend` | Este repo: API REST en Spring Boot |
| `finanzas-mx-frontend` | Web en Angular 22 |
| `finanzas-mx-notificaciones` | (Fase 2) Microservicio Jakarta EE |
| `finanzas-mx-mobile` | (Fase 3) App Flutter |

## Roadmap
1. MVP web: CETES (simulador, histórico, CETES vs. inflación) y tipo de cambio
2. Alertas por correo (Jakarta EE)
3. App móvil (Flutter)
4. ETFs y análisis técnico

## Revisar el entorno
```powershell
.\scripts\verificar-entorno.ps1
```

## Decisiones de arquitectura
Ver `docs/adr/`.

## Licencia
© 2026 Enrique Montaño Espinoza. Todos los derechos reservados.
Código publicado solo para consulta y evaluación; no se permite su reutilización
sin autorización por escrito. Ver [LICENSE](LICENSE).
