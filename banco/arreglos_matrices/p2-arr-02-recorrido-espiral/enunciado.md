# Recorrido y Generación en Espiral

Implementá en el paquete `ar.unrn` la clase `MatrizEspiral` con:
- `public static int[] recorrerEspiral(int[][] matriz)`
- `public static int[][] generarEspiral(int n)`

## Reglas
- `recorrerEspiral(matriz)` recorre una matriz rectangular no vacía en sentido horario desde `(0,0)` hacia la derecha, abajo, izquierda, arriba, etc., retornando un arreglo 1D con todos sus elementos. Si la matriz es nula, vacía o irregular, lanza `IllegalArgumentException`.
- `generarEspiral(n)` genera una matriz cuadrada `n x n` llena en espiral horaria con los números `1` hasta `n * n`. Si `n <= 0`, lanza `IllegalArgumentException`.
