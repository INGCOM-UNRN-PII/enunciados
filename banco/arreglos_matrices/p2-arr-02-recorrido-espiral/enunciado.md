# Recorrido y Generación en Espiral

Implementá en el paquete `ar.unrn` la clase `MatrizEspiral` con:
- `public static int[] recorrerEspiral(int[][] matriz)`
- `public static int[][] generarEspiral(int n)`

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: `generarEspiral(4)`: los números 1 a 16 en espiral horaria desde `(0, 0)`; recorrer esta matriz con `recorrerEspiral` devuelve 1, 2, 3, …, 16.
type: matrix
title: "generarEspiral(4)"
name: espiral
values: [[1, 2, 3, 4], [12, 13, 14, 5], [11, 16, 15, 6], [10, 9, 8, 7]]
```

## Reglas
- `recorrerEspiral(matriz)` recorre una matriz rectangular no vacía en sentido horario desde `(0,0)` hacia la derecha, abajo, izquierda, arriba, etc., retornando un arreglo 1D con todos sus elementos. Si la matriz es nula, vacía o irregular, lanza `IllegalArgumentException`.
- `generarEspiral(n)` genera una matriz cuadrada `n x n` llena en espiral horaria con los números `1` hasta `n * n`. Si `n <= 0`, lanza `IllegalArgumentException`.
