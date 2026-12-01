# Análisis de Matriz Cuadrada

Implementá en el paquete `ar.unrn` la clase `AnalisisMatriz` con:
- `public static boolean esSimetrica(int[][] m)`
- `public static boolean esIdentidad(int[][] m)`
- `public static int traza(int[][] m)`

## Reglas
- Los tres métodos validan que `m` sea una matriz cuadrada no vacía (`n x n`, `n >= 1`, sin filas nulas). Si no es cuadrada o es nula/vacía, lanzan `IllegalArgumentException`.
- `esSimetrica`: `m[i][j] == m[j][i]` para todo `i, j`.
- `esIdentidad`: `1` en la diagonal principal y `0` fuera de ella.
- `traza`: suma de los elementos de la diagonal principal.
