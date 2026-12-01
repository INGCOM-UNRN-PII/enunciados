# Turno Médico (*Tell, Don't Ask*)

Implementá `EstadoTurno` (`RESERVADO`, `ATENDIDO`, `CANCELADO`) y `TurnoMedico` en `ar.unrn`.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  enum EstadoTurno {
    RESERVADO
    ATENDIDO
    CANCELADO
  }
  class TurnoMedico {
    + <<create>> TurnoMedico(String, String, LocalDateTime, int)
    + reprogramar(LocalDateTime) : void
    + marcarAtendido() : void
    + cancelar() : void
    + estaActivo() : boolean
    + seSuperponeCon(TurnoMedico) : boolean
    + paciente() : String
    + especialidad() : String
    + inicio() : LocalDateTime
    + duracionMinutos() : int
    + estado() : EstadoTurno
  }
}
TurnoMedico ..> EstadoTurno
```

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
