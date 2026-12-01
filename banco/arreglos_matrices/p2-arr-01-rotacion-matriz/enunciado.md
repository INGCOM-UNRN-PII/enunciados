# Rotación de Matriz 90 Grados

Implementá en el paquete `ar.unrn` la clase `RotacionMatriz` con:
- `public static int[][] rotar90Horario(int[][] matriz)`
- `public static int[][] rotar90Antihorario(int[][] matriz)`

## Reglas
- `matriz` debe ser rectangular no vacía (al menos 1 fila y 1 columna, todas las filas de igual longitud y sin filas nulas). Si no cumple, lanza `IllegalArgumentException`.
- Ambos métodos retornan una **nueva** matriz sin modificar la original.
- Soporta matrices rectangulares `M x N` (el resultado es `N x M`).
