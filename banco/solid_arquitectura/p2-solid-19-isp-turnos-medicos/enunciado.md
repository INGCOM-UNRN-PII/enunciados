# ISP — Gestión de turnos médicos con interfaces segregadas

Diseñá en `ar.unrn` un sistema de turnos médicos aplicando el Principio de Segregación de Interfaces (ISP), de modo que un portal de solo consulta no dependa de operaciones de escritura o cancelación.

## Especificación

1. `Turno` (record): `(String id, String paciente, String especialidad, String fechaHora)`.
2. Interfaces segregadas:
   - `ConsultorTurnos`: `List<Turno> listarPorPaciente(String paciente)` y `Optional<Turno> buscarPorId(String id)`.
   - `AgendadorTurnos`: `Turno agendar(String paciente, String especialidad, String fechaHora)`.
   - `CanceladorTurnos`: `boolean cancelar(String id)`.
3. `AgendaMedicaMemoria` (implementa `ConsultorTurnos`, `AgendadorTurnos`, `CanceladorTurnos`):
   - Genera IDs `"TURNO-1"`, `"TURNO-2"`, etc.
   - Valida que `paciente`, `especialidad` y `fechaHora` no sean nulos ni en blanco.
   - No permite agendar dos turnos con la misma `especialidad` y `fechaHora` (lanza `IllegalStateException`).
4. `PortalSoloLectura`:
   - Constructor `PortalSoloLectura(ConsultorTurnos consultor)`.
   - `int contarTurnosPaciente(String paciente)`.
5. `ModuloRecepcion`:
   - Constructor `ModuloRecepcion(AgendadorTurnos agendador, CanceladorTurnos cancelador)`.
   - `Turno registrar(String paciente, String especialidad, String fechaHora)` y `boolean anular(String id)`.
