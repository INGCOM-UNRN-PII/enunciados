# Árbol Binario de Búsqueda: inserción, búsqueda y recorridos

Implementá en el paquete `ar.unrn` la clase `ArbolBST<T extends Comparable<T>>` con inserción sin duplicados, búsqueda y los tres recorridos en profundidad clásicos.

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: El BST que resulta de insertar 50, 30, 70, 20, 40, 60 y 80: a la izquierda, los menores; a la derecha, los mayores. Inorden: 20 30 40 50 60 70 80 · preorden: 50 30 20 40 70 60 80 · postorden: 20 40 30 60 80 70 50.
type: tree
variant: bst
title: "insertar 50, 30, 70, 20, 40, 60, 80"
insert: [50, 30, 70, 20, 40, 60, 80]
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
  class ArbolBST<T extends Comparable<T>> {
    + insertar(T) : boolean
    + contiene(T) : boolean
    + minimo() : T
    + maximo() : T
    + inorden() : List<T>
    + preorden() : List<T>
    + postorden() : List<T>
    + tamanio() : int
    + estaVacio() : boolean
  }
}
```

## Requisitos

- `public boolean insertar(T valor)`: inserta `valor` y devuelve `true` si se agregó, o `false` si ya existía. Lanza `IllegalArgumentException` si `valor == null`.
- `public boolean contiene(T valor)`: devuelve `true` si `valor` está en el árbol; `false` si no está (o si `valor == null`).
- `public T minimo()`: devuelve el menor elemento. Lanza `IllegalStateException` si el árbol está vacío.
- `public T maximo()`: devuelve el mayor elemento. Lanza `IllegalStateException` si el árbol está vacío.
- `public java.util.List<T> inorden()`
- `public java.util.List<T> preorden()`
- `public java.util.List<T> postorden()`
- `public int tamanio()`
- `public boolean estaVacio()`
