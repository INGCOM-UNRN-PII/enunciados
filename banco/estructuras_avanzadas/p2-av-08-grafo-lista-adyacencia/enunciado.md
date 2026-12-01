# Grafo no dirigido con lista de adyacencia

Implementá en el paquete `ar.unrn` la clase `GrafoNoDirigido<T>` utilizando un mapa de listas/conjuntos de adyacencia, sin lazos (`u == v`) ni aristas duplicadas.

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
