# Detección de puentes (aristas críticas) en grafos

Implementá en el paquete `ar.unrn` la clase `DetectorPuentes` para un grafo simple no dirigido de `n` vértices (`0` a `n - 1`) utilizando el algoritmo de **Tarjan** en tiempo **O(V + E)**.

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
