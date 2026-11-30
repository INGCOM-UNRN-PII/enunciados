# Objeto Valor Inmutable `RangoFechas`

Implementá `RangoFechas` en `ar.unrn` garantizando el invariante `desde <= hasta`.

## Contrato
- Constructor `RangoFechas(LocalDate desde, LocalDate hasta)`:
  - Ninguna fecha puede ser `null` y `!desde.isAfter(hasta)` (si falla, `IllegalArgumentException`).
- `boolean contiene(LocalDate fecha)`: inclusive ambos extremos.
- `boolean seSolapaCon(RangoFechas otro)`: `true` si comparten al menos un día.
- `long diasTotales()`: cantidad de días inclusivos (ej. mismo día = 1).
- `RangoFechas extenderHasta(LocalDate nuevaHasta)`: devuelve un nuevo `RangoFechas` si `nuevaHasta` es posterior o igual a `hasta` (si es anterior, `IllegalArgumentException`).
