# Fenwick Tree (Binary Indexed Tree) para sumas de rango

Implementá en el paquete `ar.unrn` la clase `FenwickTree` para soportar actualizaciones puntuales y consultas de suma de prefijo y rango en tiempo **O(log n)** usando índices 0-based en la API pública.

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: Para `{3, 2, -1, 6, 5, 4, -3, 3}`, cada casilla interna `t[i]` (índices desde 1) guarda la suma de las últimas `i & -i` posiciones. `sumaPrefijo(6)` (posición interna 7) suma t[7] + t[6] + t[4] = −3 + 9 + 10 = 16, sacando el bit más bajo en cada paso.
type: trace_table
title: "Árbol de Fenwick de {3, 2, -1, 6, 5, 4, -3, 3}"
operationHeader: "i (interno)"
operations: ["1", "2", "3", "4", "5", "6", "7", "8"]
columns: ["i & -i", "cubre (1-based)", "t[i]"]
rows:
  - [1, "[1..1]", 3]
  - [2, "[1..2]", 5]
  - [1, "[3..3]", -1]
  - [4, "[1..4]", 10]
  - [1, "[5..5]", 5]
  - [2, "[5..6]", 9]
  - [1, "[7..7]", -3]
  - [8, "[1..8]", 19]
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
  class FenwickTree {
    + <<create>> FenwickTree(int)
    + <<create>> FenwickTree(int[])
    + sumarEn(int, long) : void
    + sumaPrefijo(int) : long
    + sumaRango(int, int) : long
  }
}
```

## Requisitos

- `public FenwickTree(int n)`: crea un árbol para `n` elementos inicializados en `0`. Si `n <= 0`, lanza `IllegalArgumentException`.
- `public FenwickTree(int[] valoresIniciales)`: construye el árbol a partir de los valores dados. Si `valoresIniciales == null || valoresIniciales.length == 0`, lanza `IllegalArgumentException`.
- `public void sumarEn(int indice, long delta)`: suma `delta` a la posición `indice` (`0 <= indice < n`).
- `public long sumaPrefijo(int hasta)`: devuelve la suma de `0` a `hasta` inclusive (`0 <= hasta < n`).
- `public long sumaRango(int desde, int hasta)`: devuelve la suma en `[desde, hasta]` inclusive. Si `desde < 0 || hasta >= n || desde > hasta`, lanza `IllegalArgumentException`.
