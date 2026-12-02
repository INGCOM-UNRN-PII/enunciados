# Detección de puentes (aristas críticas) en grafos

Implementá en el paquete `ar.unrn` la clase `DetectorPuentes` para un grafo simple no dirigido de `n` vértices (`0` a `n - 1`) utilizando el algoritmo de **Tarjan** en tiempo **O(V + E)**.

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```plantuml
:caption: Un puente es una arista cuya eliminación desconecta el grafo: las del triángulo 0–1–2 están en un ciclo y no lo son; 1–3 y 3–4 sí. `encontrarPuentes()` devuelve [[1, 3], [3, 4]].
:name: algoritmo
@startdot
graph G {
  rankdir=LR;
  node [shape=circle, fontname="Helvetica", fontsize=12];
  edge [fontname="Helvetica", fontsize=10];
0 -- 1; 1 -- 2; 2 -- 0;
  1 -- 3 [color=red, penwidth=3, label="puente"];
  3 -- 4 [color=red, penwidth=3, label="puente"];
}
@enddot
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
  class DetectorPuentes {
    + <<create>> DetectorPuentes(int)
    + agregarArista(int, int) : void
    + encontrarPuentes() : List<int[]>
  }
}
```

## Requisitos

- `public DetectorPuentes(int vertices)`: si `vertices <= 0`, lanza `IllegalArgumentException`.
- `public void agregarArista(int u, int v)`: valida `0 <= u, v < vertices` y `u != v` (sin lazos).
- `public List<int[]> encontrarPuentes()`: devuelve los puentes normalizados como pares `[min(u, v), max(u, v)]`, ordenados primero por el primer vértice y luego por el segundo.
