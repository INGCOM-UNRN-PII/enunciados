# TPI 2026 - Anexo de Dominio: Clínica

Este anexo se rige por `TPI-2026-UNIFICADO.md`. Todas las reglas de TP8 y TP9 son obligatorias y deben reutilizarse.

## Modelo del dominio

- `MultiGestorSalud`: administra multiples centros medicos.
- `CentroMedico`: unidad operativa con especialidad principal.
- `Turno`: item operativo con ID, fecha/hora, prioridad y estado.
- `Paciente`: actor principal (DNI único).
- `Medico`: actor profesiónal asociado al turno.
- `EventoClinico`: historial inmutable por turno.

Cada `CentroMedico` debe incorporar una agenda reutilizada de TP9 para gestionar actores (pacientes/medicos o ambos,
según diseño).

## Casos de uso mínimos

1. Crear y eliminar centro médico.
2. Programar y cancelar turno.
3. Asociar paciente y médico a turno.
4. Buscar turno por ID y paciente por DNI.
5. Listar turnos por fecha/hora y por prioridad.
6. Registrar eventos clínicos por turno.
7. Obtener métricas por centro y globales.
8. Limpiar centro sin afectar otros centros.

## Reglas de negocio obligatorias

- No duplicar turnos por ID.
- Un paciente no puede tener turnos superpuestos en el mismo centro.
- [Complejidad extra] Un paciente no puede tener turnos superpuestos en distintos centros del mismo gestor.
- La prioridad de atención debe respetar `URGENCIA > CONSULTA > CONTROL`.
- El historial del turno es append-only (sin borrado de eventos intermedios).

## Métricas mínimas

- Turnos programados, atendidos y cancelados (por centro y global).
- Tiempo promedio de espera por prioridad.
- Edad promedio de pacientes atendidos.

## Patrones sugeridos para este dominio

- Nivel A: `Adapter` o `Facade` para integrar Agenda TP9 con actores clínicos.
- Nivel B: `Strategy` (orden/triage), `Observer` (notificaciónes), `State` o `Command` (ciclo de vida de turnos).

## Validación especifica

- Tests de solapamiento horario intra-centro y multicentro.
- Tests de transición de estado del turno.
- Tests de persistencia y reconstrucción de historial clínico.
