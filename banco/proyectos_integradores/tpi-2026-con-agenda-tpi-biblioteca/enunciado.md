# TPI 2026 - Anexo de Dominio: Biblioteca Digital

Este anexo se rige por `TPI-2026-UNIFICADO.md`. Todas las reglas de TP8 y TP9 son obligatorias y deben reutilizarse.

## Modelo del dominio

- `MultiGestorBibliotecas`: administra multiples bibliotecas.
- `Biblioteca`: unidad operativa con sede y reglamento.
- `Prestamo`: item operativo con ID, fechas, estado y sanciónes.
- `UsuarioBiblioteca`: actor principal (DNI o legajo único).
- `EventoPrestamo`: historial inmutable del ciclo del préstamo.

Cada `Biblioteca` debe incorporar una agenda reutilizada de TP9 para usuarios y contactos administrativos.

### 🧩 Diagrama de clases

```plantuml
:caption: Modelo del dominio del anexo, según los roles de la consigna unificada: el gestor administra las unidades, cada unidad tiene sus ítems operativos y cada ítem su historial de eventos.
:name: diagrama-clases
hide empty members
set separator none
skinparam shadowing false
skinparam classAttributeIconSize 0
class MultiGestorBibliotecas <<gestor>>
class Biblioteca <<unidad>>
class Prestamo <<ítem>>
class UsuarioBiblioteca <<actor>>
class EventoPrestamo <<evento>>
MultiGestorBibliotecas "1" o-- "*" Biblioteca : administra
Biblioteca "1" *-- "*" Prestamo
Prestamo "*" --> "1" UsuarioBiblioteca
Prestamo "1" *-- "*" EventoPrestamo : historial
class "Agenda (TP9)" as Agenda #f4f4f4
Biblioteca *-- Agenda
```

## Casos de uso mínimos

1. Crear y eliminar biblioteca.
2. Registrar y dar de baja material bibliográfico.
3. Crear, renovar y cerrar préstamos.
4. Asociar usuario a préstamo y validar cupos.
5. Buscar préstamo por ID y usuario por identificador.
6. Listar préstamos por vencimiento y por estado.
7. Registrar eventos de préstamo (retiro, renovación, devolución, multa).
8. Obtener métricas por biblioteca y globales.
9. Limpiar biblioteca sin afectar otras.

## Reglas de negocio obligatorias

- No duplicar material por código interno.
- No permitir préstamos si el usuario supera el límite activo.
- [Complejidad extra] Reservas con cola de espera y promoción automática al liberarse una copia.
- Multa automática por atraso según días vencidos.
- Historial de préstamo append-only (no se permite eliminar o modificar los registros).

## Métricas mínimas

- Préstamos activos, vencidos y cerrados.
- Tiempo promedio de devolución por tipo de material.
- Tasa de morosidad por biblioteca.

## Patrones sugeridos para este dominio

- Nivel A: `Adapter` para integrar Agenda TP9 con usuarios.
- Nivel B: `State` (ciclo del préstamo), `Observer` (avisos de vencimiento), `Strategy` (cálculo de multa).

## Validación especifica

- Tests de límites de préstamos y renovaciónes invalidas.
- Tests de cola de reservas y promoción de usuario.
- Tests de persistencia de historial y multas.
