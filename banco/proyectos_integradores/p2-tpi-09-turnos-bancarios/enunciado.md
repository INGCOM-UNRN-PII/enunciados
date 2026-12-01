# Sistema de turnos bancarios con prioridades

Implementá en el paquete `ar.unrn` un sistema de turnos bancarios:

- `PrioridadTurno` (enum): `VIP(3)`, `PRIORITARIO(2)`, `GENERAL(1)` con `int nivel()`.
- `Turno(String codigo, PrioridadTurno prioridad)`
- `GestorTurnos`:
  - `Turno emitirTurno(PrioridadTurno prioridad)`: genera códigos secuenciales `T-1`, `T-2`, ... y los encola respetando prioridad descendente y orden FIFO (orden de llegada) ante igual prioridad.
  - `Optional<Turno> atenderSiguiente()`: extrae el siguiente turno a atender.
  - `int enEspera()` y `int atendidosTotal()`.

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class GestorTurnos {
    + emitirTurno(PrioridadTurno) : Turno
    + atenderSiguiente() : Optional<Turno>
    + enEspera() : int
    + atendidosTotal() : int
  }
  enum PrioridadTurno {
    VIP
    PRIORITARIO
    GENERAL
    + nivel() : int
  }
  class Turno <<record>>
}
GestorTurnos ..> PrioridadTurno
GestorTurnos ..> Turno
```
