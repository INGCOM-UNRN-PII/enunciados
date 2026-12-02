# Ventana Deslizante Máxima

Implementá en el paquete `ar.unrn` la clase `VentanaDeslizante` con:
- `public static int[] maximoPorVentana(int[] datos, int k)`
- `public static int sumaMaximaVentana(int[] datos, int k)`

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: Con `k = 3`, la ventana se corre de a una posición; el máximo de cada una forma el resultado de `maximoPorVentana`.
- type: array
  title: "datos, con la ventana que empieza en i = 2"
  values: [1, 3, -1, -3, 5, 3, 6, 7]
  range: {start: 2, stop: 5, label: "máximo 5"}
- type: array
  title: "maximoPorVentana(datos, 3)"
  values: [3, 3, 5, 5, 6, 7]
```

## Reglas
- `datos` no puede ser `null` ni vacío, y `1 <= k <= datos.length`. Si no se cumple, lanza `IllegalArgumentException`.
- `maximoPorVentana(datos, k)` retorna un arreglo de longitud `datos.length - k + 1` donde la posición `i` es el máximo de `datos[i .. i + k - 1]`.
- `sumaMaximaVentana(datos, k)` retorna la mayor suma posible entre todos los subarreglos contiguos de longitud `k` (en $O(n)$).
