# Filtro de Registros de Log

Implementá `NivelLog`, `RegistroLog` y `FiltroLogs` en `ar.unrn`.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class FiltroLogs {
    + filtrar(List<RegistroLog>, NivelLog, LocalDateTime, LocalDateTime) : List<RegistroLog>
  }
  enum NivelLog {
    INFO
    WARN
    ERROR
  }
  class RegistroLog <<record>>
}
FiltroLogs ..> NivelLog
FiltroLogs ..> RegistroLog
```

## Especificación
- `NivelLog`: `INFO`, `WARN`, `ERROR`.
- `RegistroLog(LocalDateTime fechaHora, NivelLog nivel, String mensaje)`.
- `FiltroLogs`:
  - `List<RegistroLog> filtrar(List<RegistroLog> logs, NivelLog nivelMinimo, LocalDateTime desde, LocalDateTime hasta)`:
    - Si `desde.isAfter(hasta)`, lanzá `IllegalArgumentException`.
    - Incluye los logs con `nivel.ordinal() >= nivelMinimo.ordinal()` y cuya `fechaHora` esté en `[desde, hasta]` (inclusive ambos extremos).
