# Rango de fechas con invariante validado

Implementá en el paquete `ar.unrn`:

1. `RangoInvalidoException` (unchecked, hereda de `RuntimeException`).
2. `RangoFechas` con:
   - Constructor `public RangoFechas(LocalDate inicio, LocalDate fin)` (si alguno es `null` o `inicio.isAfter(fin)`, lanzá `RangoInvalidoException`).
   - `public boolean contiene(LocalDate fecha)` (si `fecha == null`, lanzá `IllegalArgumentException`; incluye extremos).
   - `public long diasInclusivos()` (cantidad de días entre `inicio` y `fin` inclusive, ej. mismo día = `1`).
