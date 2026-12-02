# Análisis de Matriz Cuadrada

Implementá en el paquete `ar.unrn` la clase `AnalisisMatriz` con:
- `public static boolean esSimetrica(int[][] m)`
- `public static boolean esIdentidad(int[][] m)`
- `public static int traza(int[][] m)`

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: Una matriz simétrica (`m[i][j] == m[j][i]`): la diagonal principal, resaltada, es el eje de simetría y su suma es la traza (1 + 4 + 6 = 11).
type: matrix
title: "Simétrica, traza 11"
values: [[1, 7, 3], [7, 4, 5], [3, 5, 6]]
highlight: [[0, 0], [1, 1], [2, 2]]
```

## Reglas
- Los tres métodos validan que `m` sea una matriz cuadrada no vacía (`n x n`, `n >= 1`, sin filas nulas). Si no es cuadrada o es nula/vacía, lanzan `IllegalArgumentException`.
- `esSimetrica`: `m[i][j] == m[j][i]` para todo `i, j`.
- `esIdentidad`: `1` en la diagonal principal y `0` fuera de ella.
- `traza`: suma de los elementos de la diagonal principal.
