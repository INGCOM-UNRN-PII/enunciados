# Triángulo de Pascal

Implementá en el paquete `ar.unrn` la clase `TrianguloPascal` con:
- `public static long coeficienteBinomial(int n, int k)`
- `public static long[] fila(int n)`

## Reglas
- `coeficienteBinomial(n, k)` calcula $inom{n}{k}$ de forma iterativa evitando overflow intermedio innecesario (`n >= 0`, `0 <= k <= n`). Si no se cumple, lanza `IllegalArgumentException`.
- `fila(n)` retorna un arreglo `long[]` con la fila `n`-ésima del triángulo de Pascal (índice base 0: `fila(0) = {1}`, `fila(3) = {1, 3, 3, 1}`). Si `n < 0`, lanza `IllegalArgumentException`.
