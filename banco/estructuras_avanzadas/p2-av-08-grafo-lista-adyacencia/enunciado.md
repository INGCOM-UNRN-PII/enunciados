# Grafo no dirigido con lista de adyacencia

Implementá en el paquete `ar.unrn` la clase `GrafoNoDirigido<T>` utilizando un mapa de listas/conjuntos de adyacencia, sin lazos (`u == v`) ni aristas duplicadas.

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```plantuml
:caption: Un grafo no dirigido con sus listas de adyacencia: cada arista aparece en las dos (A–C está en la de A y en la de C) y el grado es el largo de la lista.
:name: algoritmo
@startdot
graph G {
  rankdir=LR;
  node [shape=circle, fontname="Helvetica", fontsize=12];
  edge [fontname="Helvetica", fontsize=10];
A -- B; A -- C; B -- C; C -- D;
}
@enddot
```

```{dibu}
:caption: Las listas de adyacencia del grafo de arriba.
type: trace_table
title: "vecinos(v) y grado(v)"
operationHeader: Vértice
operations: ["A", "B", "C", "D"]
columns: ["vecinos", "grado"]
rows: [["B, C", 2], ["A, C", 2], ["A, B, D", 3], ["C", 1]]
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
  class GrafoNoDirigido<T> {
    + agregarVertice(T) : boolean
    + agregarArista(T, T) : boolean
    + eliminarArista(T, T) : boolean
    + sonAdyacentes(T, T) : boolean
    + vecinos(T) : Set<T>
    + grado(T) : int
    + cantidadVertices() : int
    + cantidadAristas() : int
  }
}
```

## Requisitos

- `public boolean agregarVertice(T v)`: agrega `v` si no existía. Lanza `IllegalArgumentException` si `v == null`.
- `public boolean agregarArista(T u, T v)`: agrega ambos vértices si no existen y crea la arista bidireccional. Lanza `IllegalArgumentException` si `u == null`, `v == null` o `u.equals(v)`. Devuelve `false` si la arista ya existía.
- `public boolean eliminarArista(T u, T v)`
- `public boolean sonAdyacentes(T u, T v)`
- `public java.util.Set<T> vecinos(T v)`: devuelve una copia inmutable de los vecinos de `v`. Lanza `IllegalArgumentException` si `v` no existe en el grafo.
- `public int grado(T v)`: lanza `IllegalArgumentException` si `v` no existe.
- `public int cantidadVertices()`
- `public int cantidadAristas()`
