# TPI 2026 - Anexo de Dominio: Red de Energía

Este anexo se rige por `TPI-2026-UNIFICADO.md`. Todas las reglas de TP8 y TP9 son obligatorias y deben reutilizarse.

## Modelo del dominio

- `MultiGestorEnergetico`: administra multiples zonas de distribución.
- `ZonaEnergetica`: unidad operativa con subestaciónes y contratos.
- `Medición`: item operativo con ID, periodo, consumo y estado.
- `ClienteEnergetico`: actor principal (NIS o DNI único).
- `EventoMedición`: historial inmutable de lectura, validación y facturación.

Cada `ZonaEnergetica` debe incorporar una agenda reutilizada de TP9 para clientes y contactos técnicos.

## Casos de uso mínimos

1. Crear y eliminar zona energética.
2. Registrar cliente y medidor en zona.
3. Registrar lectura de consumo por periodo.
4. Buscar medición por ID y cliente por identificador.
5. Listar mediciónes por consumo y por fecha.
6. Registrar eventos de medición (lectura, corrección, cierre, factura).
7. Obtener métricas por zona y globales.
8. Limpiar zona sin afectar otras.

## Reglas de negocio obligatorias

- No duplicar medición por cliente+periodo.
- No permitir lecturas negativas.
- [Complejidad extra] Tarificación por bandas horarias y escalones de consumo.
- Correcciónes solo con evento justificatorio auditado.
- Historial de medición append-only.

## Métricas mínimas

- Consumo total y promedio por zona.
- Perdidas técnicas estimadas por periodo.
- Monto facturado por banda tarifaria.

## Patrones sugeridos para este dominio

- Nivel A: `Adapter` para integrar Agenda TP9 con clientes.
- Nivel B: `Strategy` (tarifas), `Command` (ajustes auditables), `Observer` (alertas de consumo anómalo).

## Validación especifica

- Tests de tarifación escalonada y horaria.
- Tests de correcciónes auditadas.
- Tests de persistencia de mediciónes y facturas.
