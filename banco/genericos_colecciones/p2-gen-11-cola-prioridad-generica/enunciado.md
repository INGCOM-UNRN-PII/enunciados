# Cola de Prioridad Genérica `ColaPrioridad<T>`

Implementá `ColaPrioridad<T>` en `ar.unrn` recibiendo un `Comparator<? super T>` en el constructor:
- `void encolar(T elemento)` (no permite `null`).
- `T desencolar()` (lanza `NoSuchElementException` si está vacía).
- `T siguiente()` (lanza `NoSuchElementException` si está vacía).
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
  class ColaPrioridad<T> {
    + <<create>> ColaPrioridad(Comparator<?super T>)
    + encolar(T) : void
    + desencolar() : T
    + siguiente() : T
    + estaVacia() : boolean
    + tamanio() : int
  }
}
```
