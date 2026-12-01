# Objeto Valor Inmutable `Porcentaje`

Implementá la clase inmutable `Porcentaje` en `ar.unrn` usando puntos básicos enteros (`0` a `10000`, donde `10000` equivale a `100.00%` y `1550` a `15.50%`) para evitar imprecisiones de punto flotante.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class Porcentaje {
    + {static} dePuntosBasicos(int) : Porcentaje
    + {static} deEntero(int) : Porcentaje
    + puntosBasicos() : int
    + aplicarA(long) : long
    + complemento() : Porcentaje
    + sumar(Porcentaje) : Porcentaje
  }
}
```

## Contratos e invariantes
- `Porcentaje.dePuntosBasicos(int bps)`: `0 <= bps <= 10000` (si no, `IllegalArgumentException`).
- `Porcentaje.deEntero(int porcentaje)`: `0 <= porcentaje <= 100` (`IllegalArgumentException`), equivale a `porcentaje * 100` puntos básicos.
- `int puntosBasicos()`.
- `long aplicarA(long montoCentavos)`: precondición `montoCentavos >= 0` (`IllegalArgumentException`). Retorna `(montoCentavos * bps) / 10000`.
- `Porcentaje complemento()`: retorna `100% - this`.
- `Porcentaje sumar(Porcentaje otro)`: `otro != null` (`IllegalArgumentException`); si la suma supera `10000` bps, lanzá `IllegalArgumentException`.
- Implementá `equals` y `hashCode` basados en `puntosBasicos`.
