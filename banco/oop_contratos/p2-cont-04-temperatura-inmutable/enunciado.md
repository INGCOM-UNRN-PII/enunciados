# Objeto Valor `Temperatura`

Implementá `Temperatura` en `ar.unrn` respetando el cero absoluto (`-273.15 °C` / `0 K`).

## Contrato
- Fábricas estáticas:
  - `Temperatura.deCelsius(double c)`
  - `Temperatura.deKelvin(double k)`
  - `Temperatura.deFahrenheit(double f)`
  - Si la temperatura equivalente es menor a `-273.15 °C`, lanzá `IllegalArgumentException`.
- `double enCelsius()`, `double enKelvin()`, `double enFahrenheit()`.
- `Temperatura sumarCelsius(double delta)`: devuelve nueva instancia validando el invariante físico.
- `equals` y `hashCode` normalizando `-0.0` a `0.0`.
