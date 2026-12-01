# Objeto Valor `Temperatura`

Implementá `Temperatura` en `ar.unrn` respetando el cero absoluto (`-273.15 °C` / `0 K`).

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class Temperatura {
    + {static} deCelsius(double) : Temperatura
    + {static} deKelvin(double) : Temperatura
    + {static} deFahrenheit(double) : Temperatura
    + enCelsius() : double
    + enKelvin() : double
    + enFahrenheit() : double
    + sumarCelsius(double) : Temperatura
  }
}
```

## Contrato
- Fábricas estáticas:
  - `Temperatura.deCelsius(double c)`
  - `Temperatura.deKelvin(double k)`
  - `Temperatura.deFahrenheit(double f)`
  - Si la temperatura equivalente es menor a `-273.15 °C`, lanzá `IllegalArgumentException`.
- `double enCelsius()`, `double enKelvin()`, `double enFahrenheit()`.
- `Temperatura sumarCelsius(double delta)`: devuelve nueva instancia validando el invariante físico.
- `equals` y `hashCode` normalizando `-0.0` a `0.0`.
