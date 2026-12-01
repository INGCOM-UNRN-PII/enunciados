# Pila Genérica `Pila<T>`

Implementá `PilaVaciaException` (unchecked) y `Pila<T>` en `ar.unrn`:
- `void apilar(T elemento)` (no permite `null`, `IllegalArgumentException`).
- `T desapilar()` (lanza `PilaVaciaException` si está vacía).
- `T cima()` (lanza `PilaVaciaException` si está vacía).
- `boolean estaVacia()` y `int tamanio()`.

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class Pila<T> {
    + apilar(T) : void
    + desapilar() : T
    + cima() : T
    + estaVacia() : boolean
    + tamanio() : int
  }
  class PilaVaciaException <<exception>>
}
class RuntimeException #f4f4f4
RuntimeException <|-- PilaVaciaException
```
