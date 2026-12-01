## Suma lenta

En el archivo [`SumaApp.java`](src/main/java/ar/unrn/SumaApp.java), Completar la función
suma, de forma que haga la suma entre dos números enteros sin hacer la operación de manera directa,
esto sería hacer sumas o restas de a uno.

La implementación debe pasar todos los tests (`gradlew check`). Como ya existen tests, no cambien el
nombre de la clase o función para que siga funcionando.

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
