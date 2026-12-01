## División lenta

Escribir una función que mediante restas sucesivas, obtenga el valor del cociente y el resto
de dos números enteros.

La función debe ser capaz de operar sobre cualquier par de números enteros sin importar su signo.

En el archivo `DivisionApp`

```java
public static long division(long dividendo, long divisor)

public static long resto(long dividendo, long divisor)
```

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class DivisionApp {
    + {static} division(long, long) : long
    + {static} resto(long, long) : long
  }
  class SumaApp {
    + {static} suma(int, int) : int
  }
}
```
