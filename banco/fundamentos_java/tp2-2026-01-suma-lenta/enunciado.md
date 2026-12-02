## Suma lenta

En el archivo [`SumaApp.java`](src/main/java/ar/unrn/SumaApp.java), Completar la función
suma, de forma que haga la suma entre dos números enteros sin hacer la operación de manera directa,
esto sería hacer sumas o restas de a uno.

La implementación debe pasar todos los tests (`gradlew check`). Como ya existen tests, no cambien el
nombre de la clase o función para que siga funcionando.

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: `suma(4, 3)` sumando de a uno: en cada vuelta el resultado sube 1 y lo que falta sumar baja 1, hasta llegar a 0. Con un sumando negativo se resta de a uno.
type: trace_table
title: "suma(4, 3) de a uno"
operationHeader: Vuelta
operations: ["inicio", "1", "2", "3"]
columns: ["resultado", "falta sumar"]
rows:
  - [4, 3]
  - [5, 2]
  - [6, 1]
  - [7, 0]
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
