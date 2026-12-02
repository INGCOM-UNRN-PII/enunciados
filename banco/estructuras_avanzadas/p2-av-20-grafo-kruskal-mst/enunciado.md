# Árbol de expansión mínima (MST) con Kruskal

Implementá en el paquete `ar.unrn` la clase `GrafoMst` para un grafo no dirigido ponderado de `n` vértices (`0` a `n - 1`) utilizando el algoritmo de **Kruskal** con Union-Find.

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```plantuml
:caption: El grafo ponderado; en negrita, las aristas que elige Kruskal.
:name: algoritmo
@startdot
graph G {
  rankdir=LR;
  node [shape=circle, fontname="Helvetica", fontsize=12];
  edge [fontname="Helvetica", fontsize=10];
1 -- 2 [label="1", penwidth=3];
  1 -- 3 [label="2", penwidth=3];
  3 -- 4 [label="2", penwidth=3];
  0 -- 2 [label="3", penwidth=3];
  0 -- 1 [label="4", style=dashed];
  2 -- 3 [label="4", style=dashed];
  2 -- 4 [label="5", style=dashed];
}
@enddot
```

```{dibu}
:caption: Kruskal: las aristas se recorren de menor a mayor peso y se toma cada una que une dos componentes distintas (Union-Find); las que cerrarían un ciclo se descartan. Con 4 aristas (`n − 1`) ya está: costo 8.
type: trace_table
title: "costoMst()"
operationHeader: Arista
operations: ["1–2 (1)", "1–3 (2)", "3–4 (2)", "0–2 (3)", "0–1 (4)", "2–3 (4)", "2–4 (5)"]
columns: ["¿une componentes distintas?", "costo acumulado"]
rows:
  - ["sí", 1]
  - ["sí", 3]
  - ["sí", 5]
  - ["sí → 4 aristas, completo", 8]
  - ["no se mira", 8]
  - ["no se mira", 8]
  - ["no se mira", 8]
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
  class GrafoMst {
    + <<create>> GrafoMst(int)
    + agregarArista(int, int, int) : void
    + costoMst() : int
    + cantidadAristasMst() : int
  }
}
```

## Requisitos

- `public GrafoMst(int vertices)`: si `vertices <= 0`, lanza `IllegalArgumentException`.
- `public void agregarArista(int u, int v, int peso)`: valida `0 <= u, v < vertices` (si no, lanza `IllegalArgumentException`).
- `public int costoMst()`: devuelve el costo total del árbol de expansión mínima. Si el grafo no es conexo (no existe árbol de expansión que cubra los `n` vértices), lanza `IllegalStateException`.
- `public int cantidadAristasMst()`: devuelve la cantidad de aristas en el MST (`vertices - 1` si es conexo), o lanza `IllegalStateException` si no es conexo.
