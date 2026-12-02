# Triángulo de Pascal

Implementá en el paquete `ar.unrn` la clase `TrianguloPascal` con:
- `public static long coeficienteBinomial(int n, int k)`
- `public static long[] fila(int n)`

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: Las primeras filas del triángulo de Pascal: cada valor interior es la suma de los dos de arriba, y `fila(4)` es `{1, 4, 6, 4, 1}`.
type: matrix
variant: java
title: "Filas 0 a 4 del triángulo de Pascal"
name: pascal
elementType: long
values: [[1], [1, 1], [1, 2, 1], [1, 3, 3, 1], [1, 4, 6, 4, 1]]
```

## Reglas
- `coeficienteBinomial(n, k)` calcula $inom{n}{k}$ de forma iterativa evitando overflow intermedio innecesario (`n >= 0`, `0 <= k <= n`). Si no se cumple, lanza `IllegalArgumentException`.
- `fila(n)` retorna un arreglo `long[]` con la fila `n`-ésima del triángulo de Pascal (índice base 0: `fila(0) = {1}`, `fila(3) = {1, 3, 3, 1}`). Si `n < 0`, lanza `IllegalArgumentException`.
