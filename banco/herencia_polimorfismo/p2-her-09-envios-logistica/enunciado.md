# Envíos Logísticos

Implementá `Envio` (abstracta) con `pesoKg` (`> 0`), `abstract double calcularCosto()` y `abstract int diasEstimados()`.
Subclases:
- `EnvioLocal(double pesoKg)`: costo `1000 + pesoKg * 100`, 1 día.
- `EnvioNacional(double pesoKg, int distanciaKm)`: costo `2000 + pesoKg * 150 + distanciaKm * 5`, días `1 + (distanciaKm / 500)`.
- `EnvioInternacional(double pesoKg, double arancelFijo)`: costo `5000 + pesoKg * 800 + arancelFijo`, 7 días.

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  abstract class Envio {
    + <<create>> Envio(double)
    + {abstract} calcularCosto() : double
    + {abstract} diasEstimados() : int
  }
  class EnvioInternacional {
    + <<create>> EnvioInternacional(double, double)
    + calcularCosto() : double
    + diasEstimados() : int
  }
  class EnvioLocal {
    + <<create>> EnvioLocal(double)
    + calcularCosto() : double
    + diasEstimados() : int
  }
  class EnvioNacional {
    + <<create>> EnvioNacional(double, int)
    + calcularCosto() : double
    + diasEstimados() : int
  }
}
Envio <|-- EnvioInternacional
Envio <|-- EnvioLocal
Envio <|-- EnvioNacional
```
