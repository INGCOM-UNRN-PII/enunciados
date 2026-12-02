# Métricas estructurales de un BST: altura, hojas y nivel

Implementá en el paquete `ar.unrn` la clase `ArbolMetricasBST<T extends Comparable<T>>` con inserción y cálculo de métricas estructurales.

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: Con 8, 3, 10, 1, 6, 14, 4, 7 y 13: 9 nodos, 4 hojas (1, 4, 7 y 13) y altura 3 (el camino más largo, 8 → 3 → 6 → 4, tiene 3 aristas). `nivelDe(6)` es 2.
type: tree
variant: bst
title: "insertar 8, 3, 10, 1, 6, 14, 4, 7, 13"
insert: [8, 3, 10, 1, 6, 14, 4, 7, 13]
highlight: [1, 4, 7, 13]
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
  class ArbolMetricasBST<T extends Comparable<T>> {
    + insertar(T) : void
    + altura() : int
    + contarHojas() : int
    + contarNodos() : int
    + nivelDe(T) : int
    + recorridoPorNiveles() : List<T>
  }
}
```

## Requisitos

- `public void insertar(T valor)`: ignora duplicados, lanza `IllegalArgumentException` si `valor == null`.
- `public int altura()`: devuelve `-1` si el árbol está vacío, `0` si solo tiene raíz, y en general la longitud del camino más largo desde la raíz hasta una hoja.
- `public int contarHojas()`: devuelve la cantidad de nodos sin hijos.
- `public int contarNodos()`: devuelve la cantidad total de nodos.
- `public int nivelDe(T valor)`: devuelve la profundidad del nodo (raíz = `0`), o `-1` si `valor` no está en el árbol (o es `null`).
- `public java.util.List<T> recorridoPorNiveles()`: recorrido BFS (amplitud) de izquierda a derecha por cada nivel.
