# Conversor de unidades físicas con verificación parametrizada

Implementá `ConversorUnidades` en `ar.unrn`:

- `public double celsiusAKelvin(double c)`: si `c < -273.15`, lanza `IllegalArgumentException`. Devuelve `c + 273.15`.
- `public double kelvinACelsius(double k)`: si `k < 0`, lanza `IllegalArgumentException`. Devuelve `k - 273.15`.
- `public double celsiusAFahrenheit(double c)`: si `c < -273.15`, lanza `IllegalArgumentException`. Devuelve `c * 9.0 / 5.0 + 32.0`.
- `public double kilometrosAMillas(double km)`: si `km < 0`, lanza `IllegalArgumentException`. Devuelve `km * 0.621371`.
- Testealo con `@ParameterizedTest` (`@CsvSource`) y tolerancia numérica (`1e-4`), además de los casos límite de cero absoluto y distancias negativas.

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class ConversorUnidades {
    + celsiusAKelvin(double) : double
    + kelvinACelsius(double) : double
    + celsiusAFahrenheit(double) : double
    + kilometrosAMillas(double) : double
  }
}
```
