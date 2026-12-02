# Cola FIFO implementada con dos pilas

Implementá en el paquete `ar.unrn` la clase genérica `ColaConDosPilas<T>` que modele una cola FIFO utilizando internamente únicamente dos pilas (`ArrayDeque<T>` usadas exclusivamente con operaciones de pila `push`, `pop`, `peek`, `isEmpty`).

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: Se encola en `entrada`; al desencolar con `salida` vacía se pasan todos de `entrada` a `salida`, que queda invertida y con el más antiguo en el tope. Cada elemento se mueve una sola vez: O(1) amortizado.
type: trace_table
title: "ColaConDosPilas"
operationHeader: Operación
operations: ["encolar 1, 2, 3", "desencolar()", "encolar 4", "desencolar()"]
columns: ["entrada (base → tope)", "salida (base → tope)", "devuelve"]
rows:
  - ["1 2 3", "—", "—"]
  - ["—", "3 2", "1 (se transfirió 3 2 1)"]
  - ["4", "3 2", "—"]
  - ["4", "3", "2"]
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
  class ColaConDosPilas<T> {
    + encolar(T) : void
    + desencolar() : T
    + frente() : T
    + estaVacia() : boolean
    + tamanio() : int
  }
}
```

## Requisitos

- `public void encolar(T elemento)`: agrega un elemento al final de la cola. Si `elemento == null`, lanza `IllegalArgumentException`.
- `public T desencolar()`: extrae y devuelve el elemento del frente. Si la cola está vacía, lanza `NoSuchElementException`.
- `public T frente()`: devuelve sin extraer el elemento del frente. Si está vacía, lanza `NoSuchElementException`.
- `public boolean estaVacia()`: indica si la cola no tiene elementos.
- `public int tamanio()`: devuelve la cantidad de elementos almacenados.

## Restricción de complejidad

La operación `desencolar()` debe tener costo **O(1) amortizado**, transfiriendo elementos de la pila de entrada a la pila de salida únicamente cuando la pila de salida esté vacía.
