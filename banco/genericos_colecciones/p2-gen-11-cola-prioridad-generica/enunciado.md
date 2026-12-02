# Cola de Prioridad Genérica `ColaPrioridad<T>`

Implementá `ColaPrioridad<T>` en `ar.unrn` recibiendo un `Comparator<? super T>` en el constructor:
- `void encolar(T elemento)` (no permite `null`).
- `T desencolar()` (lanza `NoSuchElementException` si está vacía).
- `T siguiente()` (lanza `NoSuchElementException` si está vacía).
- `boolean estaVacia()` y `int tamanio()`.

### 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: Con `Comparator.naturalOrder()`, `siguiente()` es siempre el menor según el comparador, sin importar el orden de llegada; con otro comparador (por ejemplo, `reverseOrder()`) cambia el orden de salida.
type: trace_table
title: "ColaPrioridad<Integer>(Comparator.naturalOrder())"
operationHeader: Operación
operations: ["encolar(5)", "encolar(1)", "encolar(4)", "desencolar()", "desencolar()", "desencolar()"]
columns: ["elementos", "siguiente()", "devuelve"]
rows:
  - ["5", 5, "—"]
  - ["5 1", 1, "—"]
  - ["5 1 4", 1, "—"]
  - ["5 4", 4, 1]
  - ["5", 5, 4]
  - ["—", "—", 5]
```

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
