# Tarifas de Estacionamiento

Implementá `Vehiculo` (abstracta) con `patente` y `abstract double tarifaPorHora()`.
Subclases:
- `Moto`: `$500/hora`.
- `Auto`: `$1000/hora`.
- `Camioneta(String patente, boolean dobleCabina)`: `$1500/hora`, o `$1800/hora` si `dobleCabina` es `true`.
- `Estacionamiento`: `double calcularEstadia(Vehiculo v, int horas)` (`horas >= 1`, si `horas >= 12` aplica 20% de descuento sobre el total).

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class Auto {
    + <<create>> Auto(String)
    + tarifaPorHora() : double
  }
  class Camioneta {
    + <<create>> Camioneta(String, boolean)
    + tarifaPorHora() : double
  }
  class Estacionamiento {
    + calcularEstadia(Vehiculo, int) : double
  }
  class Moto {
    + <<create>> Moto(String)
    + tarifaPorHora() : double
  }
  abstract class Vehiculo {
    + <<create>> Vehiculo(String)
    + patente() : String
    + {abstract} tarifaPorHora() : double
  }
}
Vehiculo <|-- Auto
Vehiculo <|-- Camioneta
Vehiculo <|-- Moto
Estacionamiento ..> Vehiculo
```
