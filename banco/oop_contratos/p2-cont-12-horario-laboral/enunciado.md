# Objeto Valor Inmutable `HorarioLaboral`

Implementá la clase inmutable `HorarioLaboral` en `ar.unrn` usando `java.time.LocalTime`.

## Contratos e invariantes
- Constructor `HorarioLaboral(LocalTime inicio, LocalTime fin)`:
  - Ambos no nulos y `inicio.isBefore(fin)` (si no, `IllegalArgumentException`).
- `LocalTime inicio()`, `LocalTime fin()`.
- `long duracionMinutos()`.
- `boolean incluye(LocalTime hora)`: `hora != null` (`IllegalArgumentException`). Retorna `true` si `!hora.isBefore(inicio) && hora.isBefore(fin)` (intervalo `[inicio, fin)`).
- `boolean seSuperpone(HorarioLaboral otro)`: `otro != null` (`IllegalArgumentException`). Dos intervalos `[a, b)` y `[c, d)` se superponen si `a.isBefore(d) && c.isBefore(b)`.
- Implementá `equals` y `hashCode`.
