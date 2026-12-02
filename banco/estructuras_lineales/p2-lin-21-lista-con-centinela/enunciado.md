# Lista doblemente enlazada con nodo centinela

Implementá en el paquete `ar.unrn` la clase `ListaConCentinela<T>` utilizando un único nodo centinela circular (`head`/`tail` unificados en un nodo `centinela` donde `centinela.siguiente` es el primero y `centinela.anterior` es el último).

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: Un único nodo centinela (sin dato) cierra el círculo: su siguiente es el primero y su anterior, el último. Agregar o quitar en los extremos no necesita casos especiales para la lista vacía.
type: object_heap
title: "ListaConCentinela con A, B y C"
frames:
  - function: main
    vars:
      - {name: lista, type: "ListaConCentinela<String>", ref: L}
objects:
  - id: L
    type: "ListaConCentinela<String>"
    fields:
      - {name: centinela, type: "Nodo", ref: N1}
      - {name: tamanio, type: int, value: 3}
  - id: N1
    type: "Nodo"
    fields:
      - {name: dato, type: T, value: "(centinela)"}
      - {name: siguiente, type: "Nodo", ref: N2}
      - {name: anterior, type: "Nodo", ref: N4}
  - id: N2
    type: "Nodo"
    fields:
      - {name: dato, type: T, value: "A"}
      - {name: siguiente, type: "Nodo", ref: N3}
      - {name: anterior, type: "Nodo", ref: N1}
  - id: N3
    type: "Nodo"
    fields:
      - {name: dato, type: T, value: "B"}
      - {name: siguiente, type: "Nodo", ref: N4}
      - {name: anterior, type: "Nodo", ref: N2}
  - id: N4
    type: "Nodo"
    fields:
      - {name: dato, type: T, value: "C"}
      - {name: siguiente, type: "Nodo", ref: N1}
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
  class ListaConCentinela<T> {
    + <<create>> ListaConCentinela()
    + agregarPrimero(T) : void
    + agregarUltimo(T) : void
    + eliminarPrimero() : T
    + eliminarUltimo() : T
    + contiene(T) : boolean
    + tamanio() : int
    + estaVacia() : boolean
  }
}
```

## Requisitos

- `public void agregarPrimero(T elemento)` y `public void agregarUltimo(T elemento)`: si `elemento == null`, lanzan `IllegalArgumentException`.
- `public T eliminarPrimero()` y `public T eliminarUltimo()`: extraen y devuelven el elemento correspondiente; si está vacía, lanzan `NoSuchElementException`.
- `public boolean contiene(T elemento)`: devuelve `true` si está presente (`false` si es `null` o no está).
- `public int tamanio()` y `public boolean estaVacia()`.
