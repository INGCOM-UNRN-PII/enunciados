# Árbol de expansión mínima (MST) con Kruskal

Implementá en el paquete `ar.unrn` la clase `GrafoMst` para un grafo no dirigido ponderado de `n` vértices (`0` a `n - 1`) utilizando el algoritmo de **Kruskal** con Union-Find.

## Requisitos

- `public GrafoMst(int vertices)`: si `vertices <= 0`, lanza `IllegalArgumentException`.
- `public void agregarArista(int u, int v, int peso)`: valida `0 <= u, v < vertices` (si no, lanza `IllegalArgumentException`).
- `public int costoMst()`: devuelve el costo total del árbol de expansión mínima. Si el grafo no es conexo (no existe árbol de expansión que cubra los `n` vértices), lanza `IllegalStateException`.
- `public int cantidadAristasMst()`: devuelve la cantidad de aristas en el MST (`vertices - 1` si es conexo), o lanza `IllegalStateException` si no es conexo.
