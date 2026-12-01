# Juego de la Vida de Conway

Implementá en el paquete `ar.unrn` la clase `JuegoDeLaVida` con:
- `public static int contarVecinasVivas(boolean[][] tablero, int fila, int col)`
- `public static boolean[][] siguienteGeneracion(boolean[][] tablero)`

## Reglas
- `tablero` debe ser una matriz rectangular no vacía (si es nula, vacía o irregular, lanza `IllegalArgumentException`).
- Los bordes fuera del tablero se consideran celdas muertas (`false`).
- `contarVecinasVivas(tablero, fila, col)`: si `fila` o `col` está fuera de rango, lanza `IllegalArgumentException`. Cuenta las hasta 8 celdas vecinas en `true`.
- `siguienteGeneracion(tablero)` retorna una **nueva** matriz aplicando las reglas de Conway:
  - Celda viva con 2 o 3 vecinas vivas sobrevive (`true`); si no, muere (`false`).
  - Celda muerta con exactamente 3 vecinas vivas nace (`true`); si no, sigue muerta.
