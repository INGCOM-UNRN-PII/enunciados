# Objeto Valor `Fraccion`

Implementá `Fraccion` en `ar.unrn` manteniendo como invariante que:
1. El denominador siempre es positivo (`denominador > 0`). Si es negativo, el signo pasa al numerador. Si es `0`, lanzá `IllegalArgumentException`.
2. La fracción siempre se almacena en su forma **irreducible** (dividiendo por el MCD).

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class Fraccion {
    + <<create>> Fraccion(int, int)
    + numerador() : int
    + denominador() : int
    + sumar(Fraccion) : Fraccion
    + restar(Fraccion) : Fraccion
    + multiplicar(Fraccion) : Fraccion
    + dividir(Fraccion) : Fraccion
  }
}
```

## Métodos
- `Fraccion(int numerador, int denominador)`
- `int numerador()`, `int denominador()`
- `Fraccion sumar(Fraccion otra)`, `Fraccion restar(Fraccion otra)`, `Fraccion multiplicar(Fraccion otra)`, `Fraccion dividir(Fraccion otra)` (en dividir, si `otra.numerador() == 0`, lanzá `IllegalArgumentException`).
- `equals` y `hashCode`.
