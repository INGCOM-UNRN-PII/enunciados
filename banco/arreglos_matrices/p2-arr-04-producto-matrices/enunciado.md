# Producto de Matrices

Implementá en el paquete `ar.unrn` la clase `ProductoMatrices` con:
- `public static int[][] multiplicar(int[][] a, int[][] b)`

## Reglas
- `a` y `b` deben ser matrices rectangulares no vacías.
- Las columnas de `a` deben coincidir con las filas de `b` (`a[0].length == b.length`).
- Si no se cumplen las condiciones anteriores, lanza `IllegalArgumentException`.
- Retorna una nueva matriz de dimensiones `a.length x b[0].length`.
