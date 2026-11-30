# Filtro de Registros de Log

Implementá `NivelLog`, `RegistroLog` y `FiltroLogs` en `ar.unrn`.

## Especificación
- `NivelLog`: `INFO`, `WARN`, `ERROR`.
- `RegistroLog(LocalDateTime fechaHora, NivelLog nivel, String mensaje)`.
- `FiltroLogs`:
  - `List<RegistroLog> filtrar(List<RegistroLog> logs, NivelLog nivelMinimo, LocalDateTime desde, LocalDateTime hasta)`:
    - Si `desde.isAfter(hasta)`, lanzá `IllegalArgumentException`.
    - Incluye los logs con `nivel.ordinal() >= nivelMinimo.ordinal()` y cuya `fechaHora` esté en `[desde, hasta]` (inclusive ambos extremos).
