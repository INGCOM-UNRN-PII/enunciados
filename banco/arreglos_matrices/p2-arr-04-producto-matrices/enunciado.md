# Producto de Matrices

Implementá en el paquete `ar.unrn` la clase `ProductoMatrices` con:
- `public static int[][] multiplicar(int[][] a, int[][] b)`

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: `c[0][1]` es la fila 0 de `a` por la columna 1 de `b`: 1 · 6 + 2 · 8 = 22. Cada celda del producto sale así.
- type: matrix
  title: "a (fila 0)"
  name: a
  values: [[1, 2], [3, 4]]
  highlightRows: [0]
- type: matrix
  title: "b (columna 1)"
  name: b
  values: [[5, 6], [7, 8]]
  highlightCols: [1]
- type: matrix
  title: "c = a × b"
  name: c
  values: [[19, 22], [43, 50]]
  highlight: [[0, 1]]
```

## Reglas
- `a` y `b` deben ser matrices rectangulares no vacías.
- Las columnas de `a` deben coincidir con las filas de `b` (`a[0].length == b.length`).
- Si no se cumplen las condiciones anteriores, lanza `IllegalArgumentException`.
- Retorna una nueva matriz de dimensiones `a.length x b[0].length`.
