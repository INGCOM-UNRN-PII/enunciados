# Árbol de expansión mínima (MST) con Kruskal

Implementá en el paquete `ar.unrn` la clase `GrafoMst` para un grafo no dirigido ponderado de `n` vértices (`0` a `n - 1`) utilizando el algoritmo de **Kruskal** con Union-Find.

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
