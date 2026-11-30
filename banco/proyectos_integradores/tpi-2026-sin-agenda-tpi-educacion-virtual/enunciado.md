# TPI 2026 - Anexo de Dominio: Educación Virtual (sin agenda)

Este anexo se rige por `TPI-2026-UNIFICADO.md`, en **Línea B - Sin Agenda**.

## Modelo del dominio

- `MultiGestorCampus`: administra multiples campus virtuales.
- `Campus`: unidad operativa con cursos y calendarios.
- `Evaluación`: item operativo con ID, tipo, fecha y estado.
- `Estudiante`: actor principal (legajo único).
- `EventoAcademico`: historial inmutable de entregas y calificaciónes.

## Casos de uso mínimos

1. Crear y eliminar campus.
2. Crear y cerrar evaluaciónes.
3. Registrar entregas de estudiantes.
4. Buscar evaluación por ID y estudiante por legajo.
5. Listar evaluaciónes por fecha y por estado.
6. Registrar eventos (entrega, corrección, recuperatorio, cierre).
7. Obtener métricas por campus y globales.
8. Limpiar campus sin afectar otros.

## Reglas de negocio obligatorias

- No duplicar evaluaciónes por ID.
- No aceptar entregas fuera de término sin regla explicita.
- [Complejidad extra] Política de recuperatorios según rendimiento acumulado.
- Calificaciónes finales deben ser trazables a eventos.
- Historial académico append-only.

## Métricas mínimas

- Tasa de aprobación por curso.
- Promedio de nota por evaluación.
- Cumplimiento de entregas en término.

## Patrones sugeridos para este dominio

- Nivel A: `Factory Method` para tipos de evaluación.
- Nivel B: `Strategy` (cálculo de nota), `State` (ciclo de evaluación), `Observer` (notificaciónes).

## Validación especifica

- Tests de entregas fuera de término.
- Tests de política de recuperatorios.
- Tests de persistencia de entregas y eventos.

## Reutilización obligatoria (sin agenda)

- Reutilizar al menos 2 componentes de TP8.
- Reutilizar al menos 1 componente transversal de TP9.
