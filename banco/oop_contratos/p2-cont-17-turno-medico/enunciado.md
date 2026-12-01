# Turno Médico (*Tell, Don't Ask*)

Implementá `EstadoTurno` (`RESERVADO`, `ATENDIDO`, `CANCELADO`) y `TurnoMedico` en `ar.unrn`.

## Contratos e invariantes
- Constructor `TurnoMedico(String paciente, String especialidad, LocalDateTime inicio, int duracionMinutos)`:
  - `paciente` y `especialidad` no nulos ni en blanco, `inicio != null`, `duracionMinutos > 0` (`IllegalArgumentException`).
  - Inicia en `RESERVADO`.
- `void reprogramar(LocalDateTime nuevoInicio)`:
  - `nuevoInicio != null` (`IllegalArgumentException`).
  - Solo si está `RESERVADO` (si no, `IllegalStateException`).
- `void marcarAtendido()` y `void cancelar()`:
  - Solo si está `RESERVADO` (si no, `IllegalStateException`).
- `boolean estaActivo()`: `true` si `estado == RESERVADO`.
- `boolean seSuperponeCon(TurnoMedico otro)`:
  - `otro != null` (`IllegalArgumentException`).
  - Si alguno está `CANCELADO`, retorna `false`. Caso contrario verifica superposición de intervalos `[inicio, inicio + duracion)`.
- Getters: `paciente()`, `especialidad()`, `inicio()`, `duracionMinutos()`, `estado()`.
