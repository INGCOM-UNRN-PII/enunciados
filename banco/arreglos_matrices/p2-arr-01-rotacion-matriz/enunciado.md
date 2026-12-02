# Rotación de Matriz 90 Grados

Implementá en el paquete `ar.unrn` la clase `RotacionMatriz` con:
- `public static int[][] rotar90Horario(int[][] matriz)`
- `public static int[][] rotar90Antihorario(int[][] matriz)`

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: Rotar 90° en sentido horario una matriz de 2 × 3 da una de 3 × 2: la primera columna, leída de abajo hacia arriba, pasa a ser la primera fila.
- type: matrix
  title: "Original (2 × 3)"
  name: m
  values: [[1, 2, 3], [4, 5, 6]]
  highlightCols: [0]
- type: matrix
  title: "rotar90Horario(m) (3 × 2)"
  name: r
  values: [[4, 1], [5, 2], [6, 3]]
  highlightRows: [0]
```

## Reglas
- `matriz` debe ser rectangular no vacía (al menos 1 fila y 1 columna, todas las filas de igual longitud y sin filas nulas). Si no cumple, lanza `IllegalArgumentException`.
- Ambos métodos retornan una **nueva** matriz sin modificar la original.
- Soporta matrices rectangulares `M x N` (el resultado es `N x M`).
