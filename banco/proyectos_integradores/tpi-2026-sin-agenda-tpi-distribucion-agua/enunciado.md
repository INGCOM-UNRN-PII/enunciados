# TPI 2026 - Anexo de Dominio: Distribución de Agua (sin agenda)

Este anexo se rige por `TPI-2026-UNIFICADO.md`, en **Línea B - Sin Agenda**.

## Modelo del dominio

- `MultiGestorAgua`: administra multiples redes.
- `RedHidrica`: unidad operativa con sectores y válvulas.
- `IncidenciaHidrica`: item operativo con ID, gravedad y estado.
- `Valvula`: actor técnico con ID único.
- `EventoHidrico`: historial inmutable de medición y 
- reparación.

## Casos de uso mínimos

1. Crear y eliminar red hídrica.
2. Registrar y cerrar incidencias.
3. Registrar y operar válvulas.
4. Buscar incidencia por ID y valvula por ID.
5. Listar incidencias por gravedad y duración.
6. Registrar eventos (detección, aislamiento, reparación, normalización).
7. Obtener métricas por red y globales.
8. Limpiar red sin afectar otras.

## Reglas de negocio obligatorias

- No duplicar incidencias por ID.
- No normalizar red sin confirmar presión estable.
- [Complejidad extra] Aislamiento automático por sectores minimizando usuarios afectados.
- Acciónes sobre válvulas deben quedar auditadas.
- Historial hídrico append-only.

## Métricas mínimas

- Tiempo promedio de corte por incidencia.
- Perdida estimada de agua por evento.
- Cantidad de usuarios afectados por sector.

## Patrones sugeridos para este dominio

- Nivel A: `Adapter` para medidores y telemetría heterogénea.
- Nivel B: `Strategy` (aislamiento de sectores), `Observer` (alertas), `State` (ciclo de incidencia).

## Validación especifica

- Tests de aislamiento por sectores.
- Tests de transiciónes de estado y confirmación de presión.
- Tests de persistencia de incidencias y eventos.

## Reutilización obligatoria (sin agenda)

- Reutilizar al menos 2 componentes de TP8.
- Reutilizar al menos 1 componente transversal de TP9.
