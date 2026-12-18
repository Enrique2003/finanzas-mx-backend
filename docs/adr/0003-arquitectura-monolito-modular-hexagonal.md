# ADR 0003 · Monolito modular con arquitectura hexagonal ligera

- **Fecha:** 2026-12-18
- **Estado:** Aceptada

## Contexto
El backend tendrá varias funcionalidades de negocio (CETES, tipo de cambio, alertas y,
más adelante, ETFs) que consumen fuentes externas (Banxico, proveedores de mercado)
que pueden cambiar. Queremos código fácil de probar, de cambiar de proveedor y de
dividir en servicios si algún día hace falta.

## Decisión
- **Monolito modular:** el código se organiza por funcionalidad de negocio
  (`cetes`, `tipocambio`, ...), no por tipo técnico.
- **Hexagonal ligera (puertos y adaptadores)** dentro de cada módulo:
  - `dominio/`: modelo de negocio en Java puro, sin Spring ni JPA.
  - `aplicacion/`: casos de uso y `puertos/` (interfaces hacia el exterior).
  - `infraestructura/`: adaptadores `web/`, `persistencia/` y de fuentes externas.
- **`compartido/`** para piezas que usan varios módulos (p. ej. el cliente de Banxico).

```
mx.finanzasmx.backend
├── cetes/{dominio, aplicacion/puertos, infraestructura/{web, persistencia, banxico}}
├── tipocambio/...
└── compartido/banxico/
```

## Alternativas consideradas
- **Capas clásicas (controller/service/repository):** simple, pero acopla la lógica a
  la base de datos y a Banxico, y complica las pruebas y el cambio de proveedor.
- **Hexagonal pura completa:** demasiada ceremonia para el tamaño del proyecto.
- **Microservicios desde el inicio:** complejidad operativa sin necesidad real.
  Solo el servicio de notificaciones (Fase 2) será independiente.

## Consecuencias
- Unos cuantos archivos más por funcionalidad, a cambio de límites claros.
- El dominio se prueba con pruebas unitarias rápidas, sin Spring ni base de datos.
- Cambiar de proveedor de datos implica solo un nuevo adaptador.
- Más adelante se puede usar Spring Modulith para verificar los límites entre módulos.
