# Montículo binario mínimo (Min-Heap)

Implementá en el paquete `ar.unrn` la clase `MinHeap<T extends Comparable<T>>` respaldada por un `ArrayList<T>` (sin usar `PriorityQueue`).

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: Cada inserción entra al final del arreglo y flota mientras sea menor que su padre; `extraerMinimo` saca la raíz, sube el último y lo hunde. El arreglo es el árbol por niveles (hijos de `i` en `2i + 1` y `2i + 2`).
type: heap
title: "insertar 5, 3, 8, 1 y extraerMinimo()"
kind: min
values: [5, 3, 8, 1]
ops: ["extract"]
steps: true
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
  class MinHeap<T extends Comparable<T>> {
    + <<create>> MinHeap()
    + <<create>> MinHeap(List<T>)
    + insertar(T) : void
    + extraerMinimo() : T
    + verMinimo() : T
    + tamanio() : int
    + estaVacio() : boolean
  }
}
```

## Requisitos

- `public MinHeap()`
- `public MinHeap(java.util.List<T> elementos)`: construye el heap en O(n) (heapify bottom-up). Lanza `IllegalArgumentException` si la lista es nula o contiene elementos nulos.
- `public void insertar(T elemento)`: inserta y reestablece la propiedad de heap en O(log n). Lanza `IllegalArgumentException` si `elemento == null`.
- `public T extraerMinimo()`: remueve y devuelve el mínimo en O(log n). Lanza `IllegalStateException` si está vacío.
- `public T verMinimo()`: devuelve el mínimo en O(1). Lanza `IllegalStateException` si está vacío.
- `public int tamanio()`
- `public boolean estaVacio()`
