# Fusión de Arreglos Ordenados

Implementá en el paquete `ar.unrn` la clase `MergeArreglos` con:
- `public static int[] combinarOrdenados(int[] a, int[] b)`
- `public static int[] combinarSinDuplicados(int[] a, int[] b)`

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: Fusión de `a = {1, 4, 7}` y `b = {2, 4, 9}`: se compara el primero que falta de cada uno y se copia el menor (ante empate, el de `a`). Cuando uno se termina, se copia el resto del otro.
type: trace_table
title: "combinarOrdenados(a, b)"
operationHeader: Paso
operations: ["1", "2", "3", "4", "5", "6"]
columns: ["i", "j", "se copia", "resultado"]
rows:
  - [0, 0, "a[0] = 1", "{1}"]
  - [1, 0, "b[0] = 2", "{1, 2}"]
  - [1, 1, "a[1] = 4 (empate)", "{1, 2, 4}"]
  - [2, 1, "b[1] = 4", "{1, 2, 4, 4}"]
  - [2, 2, "a[2] = 7", "{1, 2, 4, 4, 7}"]
  - [3, 2, "resto de b: 9", "{1, 2, 4, 4, 7, 9}"]
```

## Reglas
- `a` y `b` no pueden ser `null` y deben estar ordenados en forma no decreciente. Si no, lanza `IllegalArgumentException`.
- `combinarOrdenados` retorna un nuevo arreglo ordenado con todos los elementos de `a` y `b` (incluyendo repeticiones).
- `combinarSinDuplicados` retorna un nuevo arreglo ordenado sin elementos repetidos.
