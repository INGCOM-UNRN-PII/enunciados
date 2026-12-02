# Cola Genérica con Capacidad Limitada

Implementá `ColaLimitada<T>` en `ar.unrn` que implemente `Iterable<T>` en orden FIFO.

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: Una `ColaLimitada` de capacidad 3 llena: `offer("D")` devuelve false sin cambiar nada y `add("D")` lanza `IllegalStateException`. Después de `poll()` (que devuelve A) hay lugar otra vez.
type: queue
variant: ring
title: "ColaLimitada(3) llena con A, B y C"
capacity: 3
frontIndex: 0
values: ["A", "B", "C"]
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
  class ColaLimitada<T> {
    + <<create>> ColaLimitada(int)
    + offer(T) : boolean
    + add(T) : void
    + poll() : T
    + peek() : T
    + isEmpty() : boolean
    + isFull() : boolean
    + size() : int
    + capacidad() : int
    + iterator() : Iterator<T>
  }
}
interface Iterable #f4f4f4
Iterable <|.. ColaLimitada
```

## Requisitos
- Constructor `ColaLimitada(int capacidad)`: `capacidad > 0` (`IllegalArgumentException`).
- `boolean offer(T elemento)`: `elemento != null` (`IllegalArgumentException`). Si está llena, retorna `false`; si no, encola y retorna `true`.
- `void add(T elemento)`: como `offer`, pero si está llena lanzá `IllegalStateException`.
- `T poll()`: desencola y retorna el primero, o `null` si está vacía.
- `T peek()`: retorna el primero sin quitarlo, o `null` si está vacía.
- `boolean isEmpty()`, `boolean isFull()`, `int size()`, `int capacidad()`.
- `Iterator<T> iterator()`: recorre en orden FIFO sin modificar la cola.
