# TPI 2026 - Anexo de Dominio: Educación Virtual (sin agenda)

Este anexo se rige por `TPI-2026-UNIFICADO.md`, en **Línea B - Sin Agenda**.

## Modelo del dominio

- `MultiGestorCampus`: administra multiples campus virtuales.
- `Campus`: unidad operativa con cursos y calendarios.
- `Evaluación`: item operativo con ID, tipo, fecha y estado.
- `Estudiante`: actor principal (legajo único).
- `EventoAcademico`: historial inmutable de entregas y calificaciónes.

### 🧩 Diagrama de clases

```plantuml
:caption: Modelo del dominio del anexo, según los roles de la consigna unificada: el gestor administra las unidades, cada unidad tiene sus ítems operativos y cada ítem su historial de eventos.
:name: diagrama-clases
hide empty members
set separator none
skinparam shadowing false
skinparam classAttributeIconSize 0
class MultiGestorCampus <<gestor>>
class Campus <<unidad>>
class "Evaluación" as Evaluacion <<ítem>>
class Estudiante <<actor>>
class EventoAcademico <<evento>>
MultiGestorCampus "1" o-- "*" Campus : administra
Campus "1" *-- "*" Evaluacion
Evaluacion "*" --> "1" Estudiante
Evaluacion "1" *-- "*" EventoAcademico : historial
```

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
