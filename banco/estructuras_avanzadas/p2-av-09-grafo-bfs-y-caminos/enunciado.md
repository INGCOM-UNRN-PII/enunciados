# Recorrido BFS y camino más corto sin peso

Implementá en el paquete `ar.unrn` la clase `BuscadorBFS<T>` que modele un grafo no dirigido y permita recorrer en amplitud y hallar caminos mínimos (en cantidad de aristas).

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
