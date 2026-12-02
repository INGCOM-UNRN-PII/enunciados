# Subarreglo de Suma Máxima (Kadane)

Implementá en el paquete `ar.unrn` la clase `Kadane` con:
- `public static int sumaMaximaSubarreglo(int[] datos)`
- `public static int[] rangoSumaMaxima(int[] datos)`

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: Kadane: en cada posición, la mejor suma que termina ahí es el elemento solo o el elemento sumado a la anterior; el máximo de esas sumas (6, del índice 3 al 6) es la respuesta.
- type: array
  title: "datos, con el subarreglo de suma máxima"
  values: [-2, 1, -3, 4, -1, 2, 1, -5, 4]
  range: {start: 3, stop: 7, label: "suma 6"}
- type: trace_table
  title: "Sumas que terminan en cada posición"
  operationHeader: i
  operations: ["0", "1", "2", "3", "4", "5", "6", "7", "8"]
  columns: ["datos[i]", "mejor terminando en i", "mejor hasta acá"]
  rows:
    - [-2, -2, -2]
    - [1, 1, 1]
    - [-3, -2, 1]
    - [4, 4, 4]
    - [-1, 3, 4]
    - [2, 5, 5]
    - [1, 6, 6]
    - [-5, 1, 6]
    - [4, 5, 6]
```

## Reglas
- `datos` no puede ser `null` ni vacío (si lo es, lanza `IllegalArgumentException`).
- El subarreglo debe contener al menos **un** elemento (incluso si todos son negativos).
- `rangoSumaMaxima` retorna `new int[]{inicio, fin, suma}` con los índices inclusivos `inicio <= fin` y la `suma` máxima. Ante empates, preferí el subarreglo que comienza antes (y si coincide inicio, el más corto).
