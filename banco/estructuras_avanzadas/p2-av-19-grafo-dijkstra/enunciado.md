# Caminos mínimos en grafo ponderado con Dijkstra

Implementá en el paquete `ar.unrn` la clase `GrafoDijkstra` para un grafo dirigido con pesos no negativos sobre `n` vértices (`0` a `n - 1`) y el algoritmo de Dijkstra usando `PriorityQueue`.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class GrafoDijkstra {
    + <<create>> GrafoDijkstra(int)
    + agregarArista(int, int, int) : void
    + distanciasDesde(int) : int[]
    + caminoMinimo(int, int) : List<Integer>
  }
}
```

## Requisitos

- `public GrafoDijkstra(int vertices)`: si `vertices <= 0`, lanza `IllegalArgumentException`.
- `public void agregarArista(int origen, int destino, int peso)`: valida índices en `[0, vertices - 1]` y `peso >= 0` (si no, lanza `IllegalArgumentException`).
- `public int[] distanciasDesde(int origen)`: devuelve un arreglo `dist` de longitud `vertices` donde `dist[v]` es la distancia mínima desde `origen` hasta `v`, o `Integer.MAX_VALUE` si `v` es inalcanzable.
- `public List<Integer> caminoMinimo(int origen, int destino)`: devuelve la lista de vértices del camino mínimo de `origen` a `destino` (incluyendo ambos), o una lista vacía si no hay camino.
