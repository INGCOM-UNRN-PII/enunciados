# Máximo en ventana deslizante con Deque

Implementá en el paquete `ar.unrn` la clase `VentanaDeslizante` con el método estático:

- `public static int[] maximosEnVentana(int[] datos, int k)`

Dado un arreglo `datos` de longitud `n` y un tamaño de ventana `k`, debe devolver un arreglo de longitud `n - k + 1` donde la posición `i` contiene el máximo del subarreglo `datos[i .. i + k - 1]`.

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: La deque guarda índices con valores decrecientes: antes de agregar `i` se sacan del fondo los menores, y del frente los que quedaron fuera de la ventana. El frente es siempre el máximo.
type: trace_table
title: "maximosEnVentana({1, 3, -1, -3, 5, 3, 6, 7}, 3)"
operationHeader: i
operations: ["0", "1", "2", "3", "4", "5", "6", "7"]
columns: ["datos[i]", "deque (índices, frente → fondo)", "máximo de la ventana"]
rows:
  - [1, "0", "—"]
  - [3, "1", "—"]
  - [-1, "1 2", 3]
  - [-3, "1 2 3", 3]
  - [5, "4", 5]
  - [3, "4 5", 5]
  - [6, "6", 6]
  - [7, "7", 7]
```

## Requisitos y complejidad

- Si `datos == null`, `k <= 0` o `k > datos.length` (cuando `datos.length > 0`), lanza `IllegalArgumentException`. Si `datos.length == 0`, devuelve `new int[0]` siempre que `k > 0`.
- Debe ejecutarse en tiempo **O(n)** utilizando una `Deque<Integer>` monótona decreciente de índices.
