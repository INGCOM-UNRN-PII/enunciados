# Cafetera Automática

Implementá la clase `Cafetera` en `ar.unrn` que administre agua y granos de café para preparar distintos tipos de café.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class Cafetera {
    + <<create>> Cafetera(int, int)
    + cargarAgua(int) : void
    + cargarGranos(int) : void
    + servirEspresso() : void
    + servirLungo() : void
    + vaciar() : void
    + aguaDisponibleMl() : int
    + granosDisponiblesG() : int
    + tazasServidas() : int
  }
}
```

## Requisitos
- Constructor `Cafetera(int capacidadAguaMl, int capacidadGranosG)`: ambos `> 0` (`IllegalArgumentException`). Inicia vacía (`0` ml, `0` g).
- `void cargarAgua(int ml)`: `ml > 0` (`IllegalArgumentException`). No supera `capacidadAguaMl` (si excede, se llena hasta el máximo o lanza `IllegalArgumentException`? Especificación: si `aguaActual + ml > capacidadAguaMl`, lanzá `IllegalStateException`).
- `void cargarGranos(int gramos)`: `gramos > 0` (`IllegalArgumentException`). Si `granosActual + gramos > capacidadGranosG`, lanzá `IllegalStateException`.
- `void servirEspresso()`: consume `50` ml de agua y `10` g de granos. Si no alcanza alguno, lanzá `IllegalStateException` sin consumir nada.
- `void servirLungo()`: consume `120` ml de agua y `15` g de granos. Si no alcanza alguno, lanzá `IllegalStateException` sin consumir nada.
- `void vaciar()`.
- `int aguaDisponibleMl()`, `int granosDisponiblesG()`, `int tazasServidas()`.
