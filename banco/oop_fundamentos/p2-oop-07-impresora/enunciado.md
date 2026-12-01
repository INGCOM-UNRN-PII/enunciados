# Impresora

Implementá la clase `Impresora` en `ar.unrn` que controle hojas disponibles, nivel de tinta (`0..100`) y estado de atasco.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class Impresora {
    + <<create>> Impresora(int)
    + cargarHojas(int) : void
    + recargarTinta(int) : void
    + imprimir(int) : void
    + simularAtasco() : void
    + desatascar() : void
    + estaAtascada() : boolean
    + hojasDisponibles() : int
    + nivelTinta() : int
    + totalPaginasImpresas() : int
  }
}
```

## Requisitos
- Constructor `Impresora(int capacidadHojas)`: `capacidadHojas > 0` (`IllegalArgumentException`). Inicia con `0` hojas, `100` de tinta y sin atasco.
- `void cargarHojas(int cantidad)`: `cantidad > 0` (`IllegalArgumentException`). Si supera `capacidadHojas`, se carga hasta el tope `capacidadHojas`.
- `void recargarTinta(int porcentaje)`: `porcentaje > 0` (`IllegalArgumentException`). Se suma hasta un máximo de `100`.
- `void imprimir(int paginas)`:
  - `paginas > 0` (`IllegalArgumentException`).
  - Si está atascada, lanzá `IllegalStateException`.
  - Cada página consume `1` hoja y `1` unidad de tinta. Si falta papel o tinta, lanzá `IllegalStateException` sin modificar el estado.
- `void simularAtasco()` y `void desatascar()`.
- `boolean estaAtascada()`, `int hojasDisponibles()`, `int nivelTinta()`, `int totalPaginasImpresas()`.
