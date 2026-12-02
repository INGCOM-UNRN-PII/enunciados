# Recorrido BFS y camino más corto sin peso

Implementá en el paquete `ar.unrn` la clase `BuscadorBFS<T>` que modele un grafo no dirigido y permita recorrer en amplitud y hallar caminos mínimos (en cantidad de aristas).

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```plantuml
:caption: El grafo del ejemplo; en BFS desde A, los vértices se descubren por capas: distancia 1 (B, C), 2 (D, F) y 3 (E).
:name: algoritmo
@startdot
graph G {
  rankdir=LR;
  node [shape=circle, fontname="Helvetica", fontsize=12];
  edge [fontname="Helvetica", fontsize=10];
A -- B; A -- C; B -- D; C -- D; D -- E; C -- F;
}
@enddot
```

```{dibu}
:caption: BFS desde A con una cola: el orden de visita es A, B, C, D, F, E y `caminoMasCorto(A, E)` es A → B → D → E (3 aristas), reconstruido desde los predecesores.
type: trace_table
title: "recorrerBFS(A)"
operationHeader: Desencolado
operations: ["A", "B", "C", "D", "F", "E"]
columns: ["se encolan (predecesor)", "cola", "distancia"]
rows:
  - ["B (A), C (A)", "B C", 0]
  - ["D (B)", "C D", 1]
  - ["F (C)", "D F", 1]
  - ["E (D)", "F E", 2]
  - ["—", "E", 2]
  - ["—", "—", 3]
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
  class BuscadorBFS<T> {
    + agregarVertice(T) : void
    + agregarArista(T, T) : void
    + recorrerBFS(T) : List<T>
    + caminoMasCorto(T, T) : List<T>
    + distanciaMinima(T, T) : int
  }
}
```

## Requisitos

- `public void agregarArista(T u, T v)`: agrega vértices y arista no dirigida. Lanza `IllegalArgumentException` si algún vértice es `null`.
- `public void agregarVertice(T v)`
- `public java.util.List<T> recorrerBFS(T origen)`: devuelve los vértices visitados en orden BFS. Lanza `IllegalArgumentException` si `origen` no existe.
- `public java.util.List<T> caminoMasCorto(T origen, T destino)`: devuelve una lista desde `origen` hasta `destino` inclusive con la mínima cantidad de aristas, o lista vacía si no hay camino. Lanza `IllegalArgumentException` si `origen` o `destino` no existen.
- `public int distanciaMinima(T origen, T destino)`: devuelve la cantidad mínima de aristas entre `origen` y `destino`, o `-1` si no están conectados.
