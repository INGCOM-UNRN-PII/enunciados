# Podómetro y Racha Diaria

Implementá la clase `ContadorPasos` en `ar.unrn` que registre pasos diarios, calcule distancia y mantenga la racha de días consecutivos cumpliendo la meta.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class ContadorPasos {
    + <<create>> ContadorPasos(int, double)
    + registrarPasos(int) : void
    + distanciaRecorridaMetros() : double
    + cumplioMeta() : boolean
    + cerrarDia() : void
    + pasosHoy() : int
    + rachaDias() : int
    + metaDiaria() : int
  }
}
```

## Requisitos
- Constructor `ContadorPasos(int metaDiaria, double longitudPasoMetros)`:
  - `metaDiaria > 0` y `longitudPasoMetros > 0` (`IllegalArgumentException`).
- `void registrarPasos(int pasos)`: `pasos > 0` (`IllegalArgumentException`).
- `double distanciaRecorridaMetros()`: `pasosHoy * longitudPasoMetros`.
- `boolean cumplioMeta()`: `pasosHoy >= metaDiaria`.
- `void cerrarDia()`: si `cumplioMeta()` es `true`, incrementa `rachaDias`; si no, reinicia `rachaDias` a `0`. En ambos casos reinicia `pasosHoy` a `0`.
- `int pasosHoy()`, `int rachaDias()`, `int metaDiaria()`.
