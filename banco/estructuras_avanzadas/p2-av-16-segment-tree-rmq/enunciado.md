# Árbol de segmentos para mínimo en rango (RMQ)

Implementá en el paquete `ar.unrn` la clase `SegmentTreeMin` para responder consultas de **mínimo en rango** y **actualización puntual** en tiempo **O(log n)**.

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: Árbol de segmentos de `{5, 2, 6, 3}`: cada nodo guarda el mínimo de su rango y las hojas son los datos. `minimoEnRango(1, 3)` combina el nodo [1] (2) y el nodo [2, 3] (3): 2.
type: tree
title: "SegmentTreeMin({5, 2, 6, 3})"
values: ["[0,3] → 2", "[0,1] → 2", "[2,3] → 3", "[0] 5", "[1] 2", "[2] 6", "[3] 3"]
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
  class SegmentTreeMin {
    + <<create>> SegmentTreeMin(int[])
    + actualizar(int, int) : void
    + minimoEnRango(int, int) : int
  }
}
```

## Requisitos

- `public SegmentTreeMin(int[] datos)`: si `datos == null || datos.length == 0`, lanza `IllegalArgumentException`.
- `public void actualizar(int indice, int nuevoValor)`: reemplaza el valor en `indice` (`0 <= indice < n`).
- `public int minimoEnRango(int desde, int hasta)`: devuelve el mínimo en `[desde, hasta]` inclusive. Si `desde < 0 || hasta >= n || desde > hasta`, lanza `IllegalArgumentException`.
