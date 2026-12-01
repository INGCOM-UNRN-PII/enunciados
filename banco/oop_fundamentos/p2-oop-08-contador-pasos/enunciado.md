# Podómetro y Racha Diaria

Implementá la clase `ContadorPasos` en `ar.unrn` que registre pasos diarios, calcule distancia y mantenga la racha de días consecutivos cumpliendo la meta.

## Requisitos
- Constructor `ContadorPasos(int metaDiaria, double longitudPasoMetros)`:
  - `metaDiaria > 0` y `longitudPasoMetros > 0` (`IllegalArgumentException`).
- `void registrarPasos(int pasos)`: `pasos > 0` (`IllegalArgumentException`).
- `double distanciaRecorridaMetros()`: `pasosHoy * longitudPasoMetros`.
- `boolean cumplioMeta()`: `pasosHoy >= metaDiaria`.
- `void cerrarDia()`: si `cumplioMeta()` es `true`, incrementa `rachaDias`; si no, reinicia `rachaDias` a `0`. En ambos casos reinicia `pasosHoy` a `0`.
- `int pasosHoy()`, `int rachaDias()`, `int metaDiaria()`.
