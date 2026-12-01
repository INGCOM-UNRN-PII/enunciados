# Control de Estacionamiento

Implementá la clase `Estacionamiento` en `ar.unrn` que gestione el ingreso, egreso y cobro de vehículos.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class Estacionamiento {
    + <<create>> Estacionamiento(int, double)
    + ingresar(String, int) : void
    + egresar(String, int) : double
    + lugaresDisponibles() : int
    + cantidadEstacionados() : int
    + estaEstacionado(String) : boolean
  }
}
```

## Requisitos
- Constructor `Estacionamiento(int capacidadTotal, double tarifaPorHora)`:
  - `capacidadTotal > 0` y `tarifaPorHora > 0` (`IllegalArgumentException`).
- `void ingresar(String patente, int horaIngreso)`:
  - `patente` no nula ni en blanco, `horaIngreso` en `[0, 23]` (`IllegalArgumentException`).
  - Si no hay lugares disponibles o la patente ya está estacionada, lanzá `IllegalStateException`.
- `double egresar(String patente, int horaSalida)`:
  - `horaSalida` en `[0, 23]` (`IllegalArgumentException`).
  - Si la patente no está estacionada, lanzá `IllegalStateException`.
  - Si `horaSalida < horaIngreso`, lanzá `IllegalArgumentException`.
  - Cobra `Math.max(1, horaSalida - horaIngreso) * tarifaPorHora` (mínimo 1 hora).
- `int lugaresDisponibles()`, `int cantidadEstacionados()`, `boolean estaEstacionado(String patente)`.
