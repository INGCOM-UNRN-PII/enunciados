# Validador de Tablero de Sudoku

Implementá en el paquete `ar.unrn` la clase `ValidadorSudoku` con:
- `public static boolean esFilaValida(int[][] tablero, int fila)`
- `public static boolean esColumnaValida(int[][] tablero, int col)`
- `public static boolean esSubcuadriculaValida(int[][] tablero, int filaInicio, int colInicio)`
- `public static boolean esTableroValido(int[][] tablero)`

## Reglas
- `tablero` debe ser una matriz `9 x 9` (si es `null` o no es `9 x 9`, lanza `IllegalArgumentException`).
- Las celdas válidas contienen `0` (vacía) o dígitos `1..9`. Cualquier valor fuera de `0..9` hace que retorne `false`.
- `esFilaValida` y `esColumnaValida`: `fila`/`col` en `0..8` (si está fuera de rango, lanza `IllegalArgumentException`); verifica que no haya dígitos `1..9` repetidos ni valores fuera de `0..9`.
- `esSubcuadriculaValida`: `filaInicio` y `colInicio` deben ser múltiplos de `3` en `{0, 3, 6}` (si no, lanza `IllegalArgumentException`); verifica la caja `3 x 3`.
- `esTableroValido`: retorna `true` si las 9 filas, 9 columnas y 9 subcuadrículas son válidas.
