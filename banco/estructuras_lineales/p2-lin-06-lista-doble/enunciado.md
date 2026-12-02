# Lista doblemente enlazada con iteración inversa

Implementá en el paquete `ar.unrn` la clase `ListaDoble<T>` utilizando nodos con referencias `anterior` y `siguiente`, manteniendo punteros `cabeza` y `cola`.

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: Cada nodo conoce al anterior y al siguiente: `obtener(3)` en una lista de 4 conviene recorrerla desde la cola (un paso) en vez de desde la cabeza (tres).
type: object_heap
title: "ListaDoble con 4 elementos"
frames:
  - function: main
    vars:
      - {name: lista, type: "ListaDoble<String>", ref: L}
objects:
  - id: L
    type: "ListaDoble<String>"
    fields:
      - {name: cabeza, type: "Nodo", ref: N1}
      - {name: cola, type: "Nodo", ref: N4}
      - {name: tamanio, type: int, value: 4}
  - id: N1
    type: "Nodo"
    fields:
      - {name: dato, type: T, value: "A"}
      - {name: siguiente, type: "Nodo", ref: N2}
      - {name: anterior, type: "Nodo", ref: null}
  - id: N2
    type: "Nodo"
    fields:
      - {name: dato, type: T, value: "B"}
      - {name: siguiente, type: "Nodo", ref: N3}
      - {name: anterior, type: "Nodo", ref: N1}
  - id: N3
    type: "Nodo"
    fields:
      - {name: dato, type: T, value: "C"}
      - {name: siguiente, type: "Nodo", ref: N4}
      - {name: anterior, type: "Nodo", ref: N2}
  - id: N4
    type: "Nodo"
    fields:
      - {name: dato, type: T, value: "D"}
      - {name: siguiente, type: "Nodo", ref: null}
      - {name: anterior, type: "Nodo", ref: N3}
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
  class ListaDoble<T> {
    + agregarInicio(T) : void
    + agregarFin(T) : void
    + eliminarInicio() : T
    + eliminarFin() : T
    + obtener(int) : T
    + recorrerAdelante() : List<T>
    + recorrerAtras() : List<T>
    + tamanio() : int
    + estaVacia() : boolean
  }
}
```

## Requisitos

- `public void agregarInicio(T elemento)`
- `public void agregarFin(T elemento)`
- `public T eliminarInicio()`: lanza `IllegalStateException` si está vacía.
- `public T eliminarFin()`: lanza `IllegalStateException` si está vacía.
- `public T obtener(int indice)`: optimizá el recorrido comenzando desde `cabeza` o `cola` según convenga. Lanza `IndexOutOfBoundsException` si el índice es inválido.
- `public java.util.List<T> recorrerAdelante()`
- `public java.util.List<T> recorrerAtras()`
- `public int tamanio()`
- `public boolean estaVacia()`
