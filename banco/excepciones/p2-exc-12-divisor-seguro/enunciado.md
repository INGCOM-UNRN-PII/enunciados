# División segura con excepción checked

Implementá en el paquete `ar.unrn`:

1. `DivisionPorCeroException` (checked, hereda de `Exception`).
2. `CalculadoraSegura` con:
   - `public static int dividir(int dividendo, int divisor) throws DivisionPorCeroException`
   - `public static int[] dividirTodos(int[] numeradores, int divisor) throws DivisionPorCeroException` (si `numeradores == null`, lanzá `IllegalArgumentException`).

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class CalculadoraSegura {
    + {static} dividir(int, int) : int
    + {static} dividirTodos(int[], int) : int[]
  }
  class DivisionPorCeroException <<exception>>
}
class Exception #f4f4f4
Exception <|-- DivisionPorCeroException
```
