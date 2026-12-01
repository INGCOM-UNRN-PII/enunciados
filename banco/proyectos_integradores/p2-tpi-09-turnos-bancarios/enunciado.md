# Sistema de turnos bancarios con prioridades

Implementá en el paquete `ar.unrn` un sistema de turnos bancarios:

- `PrioridadTurno` (enum): `VIP(3)`, `PRIORITARIO(2)`, `GENERAL(1)` con `int nivel()`.
- `Turno(String codigo, PrioridadTurno prioridad)`
- `GestorTurnos`:
  - `Turno emitirTurno(PrioridadTurno prioridad)`: genera códigos secuenciales `T-1`, `T-2`, ... y los encola respetando prioridad descendente y orden FIFO (orden de llegada) ante igual prioridad.
  - `Optional<Turno> atenderSiguiente()`: extrae el siguiente turno a atender.
  - `int enEspera()` y `int atendidosTotal()`.
