# Ordenamiento topológico de dependencias (Kahn)

Implementá en el paquete `ar.unrn` la clase `OrdenTopologico<T>` utilizando el algoritmo de Kahn (grados de entrada y cola).

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```plantuml
:caption: Dependencias entre materias (`requisito → dependiente`).
:name: algoritmo
@startdot
digraph G {
  rankdir=LR;
  node [shape=circle, fontname="Helvetica", fontsize=12];
  edge [fontname="Helvetica", fontsize=10];
node [shape=box];
  P1 -> P2; MAT -> P2; P2 -> ALG; MAT -> DIS;
}
@enddot
```

```{dibu}
:caption: Kahn: se encolan los vértices sin requisitos pendientes (grado de entrada 0); al sacar uno, se descuenta un grado a sus dependientes y se encolan los que llegan a 0. Orden: P1, MAT, P2, DIS, ALG. Si quedan vértices sin sacar, hay un ciclo.
type: trace_table
title: "ordenar()"
operationHeader: Sale
operations: ["inicio", "P1", "MAT", "P2", "DIS", "ALG"]
columns: ["grados de entrada que cambian", "cola", "orden"]
rows:
  - ["P1 0, MAT 0, P2 2, ALG 1, DIS 1", "P1 MAT", "—"]
  - ["P2 1", "MAT", "P1"]
  - ["P2 0, DIS 0", "P2 DIS", "P1 MAT"]
  - ["ALG 0", "DIS ALG", "P1 MAT P2"]
  - ["—", "ALG", "P1 MAT P2 DIS"]
  - ["—", "—", "P1 MAT P2 DIS ALG"]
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
  class OrdenTopologico<T> {
    + agregarVertice(T) : void
    + agregarDependencia(T, T) : void
    + ordenar() : List<T>
  }
}
```

## Requisitos

- `public void agregarVertice(T v)`
- `public void agregarDependencia(T requisito, T dependiente)`: agrega la arista dirigida `requisito -> dependiente` (es decir, `requisito` debe aparecer antes que `dependiente` en el orden). Lanza `IllegalArgumentException` si alguno es `null`.
- `public java.util.List<T> ordenar()`: devuelve una lista con un ordenamiento topológico válido de todos los vértices. Si el grafo contiene algún ciclo, lanza `IllegalStateException`.
