# TPI 2026 - Anexo de Dominio: Mercado Financiero (sin agenda)

Este anexo se rige por `TPI-2026-UNIFICADO.md`, en **Línea B - Sin Agenda**.

## Modelo del dominio

- `MultiGestorMercados`: administra multiples mercados.
- `Mercado`: unidad operativa con instrumentos y sesiónes.
- `Orden`: item operativo con ID, tipo, precio, volumen y estado.
- `CuentaTrading`: actor principal (ID único).
- `EventoTrading`: historial inmutable de ejecución y cancelación.

## Casos de uso mínimos

1. Crear y eliminar mercado.
2. Registrar y cancelar órdenes.
3. Asociar orden a cuenta de trading.
4. Buscar orden por ID y cuenta por ID.
5. Listar órdenes por precio y por prioridad temporal.
6. Registrar eventos (ingreso, match, parcial, cancelación, cierre).
7. Obtener métricas por mercado y globales.
8. Limpiar mercado sin afectar otros.

## Reglas de negocio obligatorias

- No duplicar orden por ID.
- No permitir volumen negativo o cero.
- [Complejidad extra] Motor de matching precio-tiempo con ejecuciónes parciales.
- No ejecutar orden fuera de sesión activa.
- Historial de trading append-only.

## Métricas mínimas

- Volumen total operado por instrumento.
- Slippage promedio por tipo de orden.
- Latencia promedio ingreso->ejecución.

## Patrones sugeridos para este dominio

- Nivel A: `Adapter` para proveedores de market data.
- Nivel B: `Strategy` (matching/prioridad), `Command` (ordenes auditables), `Observer` (ticker en vivo).

## Validación especifica

- Tests de matching precio-tiempo con parciales.
- Tests de restricciónes de sesión.
- Tests de persistencia de libro de órdenes y eventos.

## Reutilización obligatoria (sin agenda)

- Reutilizar al menos 2 componentes de TP8.
- Reutilizar al menos 1 componente transversal de TP9.
