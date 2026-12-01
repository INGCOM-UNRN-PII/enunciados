# Tipos de Habitación Hotelera

Implementá la jerarquía abstracta `Habitacion` en `ar.unrn` con cálculo polimórfico de tarifas.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class CabaniaFamiliar {
    + <<create>> CabaniaFamiliar(int, long, int)
  }
  abstract class Habitacion {
    + <<create>> Habitacion(int, long, int)
    + calcularTarifaCentavos(int, int) : long
    + numero() : int
    + precioBaseNocheCentavos() : long
    + capacidadMaxima() : int
  }
  class HabitacionEstandar {
    + <<create>> HabitacionEstandar(int, long)
  }
  class Suite {
    + <<create>> Suite(int, long, long)
  }
}
Habitacion <|-- CabaniaFamiliar
Habitacion <|-- HabitacionEstandar
Habitacion <|-- Suite
```

## Requisitos
- Clase abstracta `Habitacion(int numero, long precioBaseNocheCentavos, int capacidadMaxima)`:
  - `numero > 0`, `precioBaseNocheCentavos > 0`, `capacidadMaxima > 0` (`IllegalArgumentException`).
  - `public final long calcularTarifaCentavos(int noches, int huespedes)`:
    - Valida `noches >= 1` y `huespedes >= 1` (`IllegalArgumentException`).
    - Si `huespedes > capacidadMaxima`, lanzá `IllegalStateException`.
    - Delega en `protected abstract long tarifaNeta(int noches, int huespedes)`.
- Subclases:
  - `HabitacionEstandar(int numero, long precioBaseNocheCentavos)` (capacidad `2`): `noches * precioBaseNocheCentavos`.
  - `Suite(int numero, long precioBaseNocheCentavos, long cargoServicioPorNocheCentavos)` (capacidad `4`, `cargoServicio >= 0`): `noches * (precioBaseNocheCentavos + cargoServicioPorNocheCentavos)`.
  - `CabaniaFamiliar(int numero, long precioBaseNocheCentavos, int capacidadMaxima)`: si `noches >= 5`, aplica `15%` de descuento sobre el total (`total - (total * 15) / 100`).
