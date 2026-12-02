# Union-Find (Disjoint Set) con compresión de caminos y rango

Implementá en el paquete `ar.unrn` la clase `UnionFind` sobre `n` elementos numerados de `0` a `n - 1`, usando **path compression** en `encontrar` y **unión por rango** en `unir`.

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: Union-Find sobre 6 elementos: cada `unir` de dos conjuntos distintos los junta y baja en uno la cantidad de componentes; unir dos que ya estaban juntos devuelve false.
type: trace_table
title: "UnionFind(6)"
operationHeader: Operación
operations: ["inicio", "unir(0, 1)", "unir(2, 3)", "unir(1, 3)", "unir(0, 2)", "unir(4, 5)"]
columns: ["conjuntos", "cantidadComponentes()", "devuelve"]
rows:
  - ["{0} {1} {2} {3} {4} {5}", 6, "—"]
  - ["{0, 1} {2} {3} {4} {5}", 5, "true"]
  - ["{0, 1} {2, 3} {4} {5}", 4, "true"]
  - ["{0, 1, 2, 3} {4} {5}", 3, "true"]
  - ["{0, 1, 2, 3} {4} {5}", 3, "false"]
  - ["{0, 1, 2, 3} {4, 5}", 2, "true"]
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
  class UnionFind {
    + <<create>> UnionFind(int)
    + encontrar(int) : int
    + unir(int, int) : boolean
    + conectados(int, int) : boolean
    + cantidadComponentes() : int
  }
}
```

## Requisitos

- `public UnionFind(int n)`: si `n <= 0`, lanza `IllegalArgumentException`. Inicializa `n` conjuntos disjuntos.
- `public int encontrar(int x)`: devuelve el representante del conjunto de `x`. Si `x < 0 || x >= n`, lanza `IllegalArgumentException`.
- `public boolean unir(int a, int b)`: une los conjuntos de `a` y `b`; devuelve `true` si estaban separados y se unieron, o `false` si ya pertenecían al mismo conjunto.
- `public boolean conectados(int a, int b)`: indica si `a` y `b` están en el mismo conjunto.
- `public int cantidadComponentes()`: devuelve la cantidad actual de conjuntos disjuntos.
