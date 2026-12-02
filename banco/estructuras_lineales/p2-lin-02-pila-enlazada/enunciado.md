# Pila genérica con nodos enlazados

Implementá en el paquete `ar.unrn` la clase `PilaEnlazada<T>` utilizando nodos simplemente enlazados (sin usar colecciones de `java.util`).

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: La cima es el primer nodo: apilar crea un nodo que refiere a la cima anterior y desapilar avanza la cima al siguiente, las dos en O(1). Acá se apilaron A, B y C.
type: object_heap
title: "Después de apilar A, B y C"
frames:
  - function: main
    vars:
      - {name: pila, type: "PilaEnlazada<String>", ref: L}
objects:
  - id: L
    type: "PilaEnlazada<String>"
    fields:
      - {name: cima, type: "Nodo", ref: N1}
      - {name: tamanio, type: int, value: 3}
  - id: N1
    type: "Nodo"
    fields:
      - {name: dato, type: T, value: "C"}
      - {name: siguiente, type: "Nodo", ref: N2}
  - id: N2
    type: "Nodo"
    fields:
      - {name: dato, type: T, value: "B"}
      - {name: siguiente, type: "Nodo", ref: N3}
  - id: N3
    type: "Nodo"
    fields:
      - {name: dato, type: T, value: "A"}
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
  class PilaEnlazada<T> {
    + <<create>> PilaEnlazada()
    + apilar(T) : void
    + desapilar() : T
    + cima() : T
    + estaVacia() : boolean
    + tamanio() : int
    + limpiar() : void
  }
}
```

## Requisitos

- `public PilaEnlazada()`
- `public void apilar(T elemento)`: agrega en la cima en O(1). Lanza `IllegalArgumentException` si `elemento == null`.
- `public T desapilar()`: quita y retorna el elemento de la cima en O(1). Lanza `IllegalStateException` si está vacía.
- `public T cima()`: retorna el elemento de la cima sin quitarlo. Lanza `IllegalStateException` si está vacía.
- `public boolean estaVacia()`
- `public int tamanio()`
- `public void limpiar()`: vacía la pila dejando el tamaño en 0.
