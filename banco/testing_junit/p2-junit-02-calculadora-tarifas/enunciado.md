# Calculadora de Tarifas de Envío

Implementá en `ar.unrn` el enum `ModalidadEnvio` (`ESTANDAR`, `EXPRESS`) y las clases `DesgloseTarifa` y `CalculadoraTarifas`.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class CalculadoraTarifas {
    + calcular(double, int, ModalidadEnvio) : DesgloseTarifa
  }
  class DesgloseTarifa <<record>>
  enum ModalidadEnvio {
    ESTANDAR
    EXPRESS
  }
}
CalculadoraTarifas ..> DesgloseTarifa
CalculadoraTarifas ..> ModalidadEnvio
```

## Reglas de negocio
- Precondiciones en `calcular(double pesoKg, int distanciaKm, ModalidadEnvio modalidad)`:
  - `pesoKg > 0` y `pesoKg <= 50.0`, si no lanzá `IllegalArgumentException`.
  - `distanciaKm > 0`, si no lanzá `IllegalArgumentException`.
  - `modalidad != null`, si no lanzá `IllegalArgumentException`.
- Costo base: `$1500.0`.
- Costo por peso: `pesoKg * 200.0`.
- Costo por distancia: `distanciaKm * 15.0`.
- Si `modalidad == EXPRESS`, se aplica un recargo del 50% sobre `(costoBase + costoPeso + costoDistancia)`.
- `DesgloseTarifa` expone `costoBase()`, `costoPeso()`, `costoDistancia()`, `recargoExpress()` y `total()`.
