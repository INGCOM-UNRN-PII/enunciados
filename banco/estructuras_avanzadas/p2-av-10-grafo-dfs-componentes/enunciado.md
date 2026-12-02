# Recorrido DFS y componentes conexas

Implementá en el paquete `ar.unrn` la clase `AnalizadorComponentes<T>` sobre un grafo no dirigido.

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```plantuml
:caption: Un grafo con 3 componentes conexas: un DFS desde cada vértice todavía no visitado recorre exactamente una componente. `contarComponentes()` es 3 y `esConexo()` es false.
:name: algoritmo
@startdot
graph G {
  rankdir=LR;
  node [shape=circle, fontname="Helvetica", fontsize=12];
  edge [fontname="Helvetica", fontsize=10];
subgraph cluster_a { label="{1, 2, 3}"; style=dashed; 1 -- 2; 2 -- 3; 1 -- 3; }
  subgraph cluster_b { label="{4, 5}"; style=dashed; 4 -- 5; }
  subgraph cluster_c { label="{6, 7}"; style=dashed; 6 -- 7; }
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
  class AnalizadorComponentes<T> {
    + agregarVertice(T) : void
    + agregarArista(T, T) : void
    + recorrerDFS(T) : List<T>
    + componentesConexas() : List<Set<T>>
    + contarComponentes() : int
    + esConexo() : boolean
  }
}
```

## Requisitos

- `public void agregarVertice(T v)`
- `public void agregarArista(T u, T v)`
- `public java.util.List<T> recorrerDFS(T origen)`: recorrido en profundidad desde `origen`. Lanza `IllegalArgumentException` si `origen` no existe.
- `public java.util.List<java.util.Set<T>> componentesConexas()`: devuelve la lista de componentes conexas del grafo.
- `public int contarComponentes()`
- `public boolean esConexo()`: `true` si el grafo tiene exactamente 1 componente conexa (un grafo vacío se considera no conexo, o `false`).
