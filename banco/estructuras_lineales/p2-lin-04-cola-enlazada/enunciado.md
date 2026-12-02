# Cola genérica con nodos enlazados

Implementá en el paquete `ar.unrn` la clase `ColaEnlazada<T>` manteniendo referencias al primer y último nodo para garantizar inserción y extracción en O(1).

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: Con referencias al primero y al último: encolar engancha un nodo después del último y desencolar avanza el primero, las dos en O(1).
type: object_heap
title: "Cola con A, B y C"
frames:
  - function: main
    vars:
      - {name: cola, type: "ColaEnlazada<String>", ref: L}
objects:
  - id: L
    type: "ColaEnlazada<String>"
    fields:
      - {name: primero, type: "Nodo", ref: N1}
      - {name: ultimo, type: "Nodo", ref: N3}
      - {name: tamanio, type: int, value: 3}
  - id: N1
    type: "Nodo"
    fields:
      - {name: dato, type: T, value: "A"}
      - {name: siguiente, type: "Nodo", ref: N2}
  - id: N2
    type: "Nodo"
    fields:
      - {name: dato, type: T, value: "B"}
      - {name: siguiente, type: "Nodo", ref: N3}
  - id: N3
    type: "Nodo"
    fields:
      - {name: dato, type: T, value: "C"}
      - {name: siguiente, type: "Nodo", ref: null}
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
  class ColaEnlazada<T> {
    + <<create>> ColaEnlazada()
    + encolar(T) : void
    + desencolar() : T
    + frente() : T
    + estaVacia() : boolean
    + tamanio() : int
    + limpiar() : void
  }
}
```

## Requisitos

- `public ColaEnlazada()`
- `public void encolar(T elemento)`: lanza `IllegalArgumentException` si `elemento == null`.
- `public T desencolar()`: lanza `IllegalStateException` si está vacía.
- `public T frente()`: lanza `IllegalStateException` si está vacía.
- `public boolean estaVacia()`
- `public int tamanio()`
- `public void limpiar()`
