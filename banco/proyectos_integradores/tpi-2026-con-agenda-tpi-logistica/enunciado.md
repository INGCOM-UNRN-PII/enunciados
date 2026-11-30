# TPI 2026 - Anexo de Dominio: Logística

Este anexo se rige por `TPI-2026-UNIFICADO.md`. Todas las reglas de TP8 y TP9 son obligatorias y deben reutilizarse.

## Modelo del dominio

- `MultiGestorLogistico`: administra multiples centros de distribución.
- `CentroDistribución`: unidad operativa con identificación y ubicación.
- `envío`: item operativo con tracking ID, prioridad y peso.
- `Destinatario`: actor principal del envío.
- `EventoSeguimiento`: historial inmutable de estados del envío.

Cada `CentroDistribución` debe incorporar una agenda reutilizada de TP9 para actores logísticos 
    (destinatarios/remitentes/operadores, según diseño).

## Casos de uso mínimos

1. Crear y eliminar centro de distribución.
2. Registrar y eliminar envío por tracking ID.
3. Asociar actor principal al envío.
4. Buscar envío por tracking ID y por actor.
5. Listar envíos por prioridad y por peso.
6. Registrar eventos de seguimiento y cambios de estado.
7. Obtener métricas por centro y globales.
8. Vaciar centro sin afectar otros centros.

## Reglas de negocio obligatorias

- Tracking ID único global dentro del gestor.
- Transiciónes de estado válido (sin retrocesos inválidos).
- [Complejidad extra] Un envío puede migrar entre centros preservando historial y auditoria.
- El historial de seguimiento es append-only.
- Prioridades: `URGENTE > ESTANDAR > ECONOMICO`.

## Métricas mínimas

- Peso total transportado.
- Tiempo promedio entre ingreso y entrega.
- Porcentaje de envíos entregados en término.

## Patrones sugeridos para este dominio

- Nivel A: `Adapter` para integrar Agenda TP9 o `Abstract Factory` de envíos/eventos.
- Nivel B: `State` (ciclo del envío), `Observer` (alertas), `Strategy` (ruteo/priorización).

## Validación especifica

- Tests de transiciónes de estado inválido.
- Tests de migración entre centros sin perdida de historial.
- Tests de persistencia de auditoria y reconstrucción completa.
