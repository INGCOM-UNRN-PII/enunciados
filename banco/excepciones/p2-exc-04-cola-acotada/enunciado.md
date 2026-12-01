# Cola acotada con excepciones de estado

Implementá en el paquete `ar.unrn`:

1. `ColaLlenaException` (unchecked) y `ColaVaciaException` (unchecked).
2. `ColaAcotada<T>` con:
   - Constructor `public ColaAcotada(int capacidad)` (si `capacidad <= 0`, lanzá `IllegalArgumentException`).
   - `public void encolar(T elemento)` (si `elemento == null`, lanzá `IllegalArgumentException`; si está llena, lanzá `ColaLlenaException`).
   - `public T desencolar()` (si está vacía, lanzá `ColaVaciaException`).
   - `public int cantidad()` y `public int capacidad()`.

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class ColaAcotada<T> {
    + <<create>> ColaAcotada(int)
    + encolar(T) : void
    + desencolar() : T
    + cantidad() : int
    + capacidad() : int
  }
  class ColaLlenaException <<exception>>
  class ColaVaciaException <<exception>>
}
class RuntimeException #f4f4f4
RuntimeException <|-- ColaLlenaException
RuntimeException <|-- ColaVaciaException
```
