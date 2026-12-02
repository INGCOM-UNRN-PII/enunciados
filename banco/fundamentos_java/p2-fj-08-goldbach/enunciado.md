# Conjetura de Goldbach

Implementá en el paquete `ar.unrn` la clase `ConjeturaGoldbach` con:
- `public static int[] descomponer(int par)`

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: `descomponer(10)`: se prueba cada primo `p` desde el menor, hasta que `q = par − p` también es primo.
type: trace_table
title: "descomponer(10)"
operationHeader: Intento
operations: ["1", "2"]
columns: ["p", "q = 10 − p", "¿p y q primos?"]
rows:
  - [2, 8, "no (8 no es primo)"]
  - [3, 7, "sí → {3, 7}"]
```

## Reglas
- Todo número entero par mayor que `2` puede expresarse como la suma de dos números primos `p + q`.
- Si `par <= 2` o `par % 2 != 0`, lanza `IllegalArgumentException`.
- Retorna un arreglo `new int[]{p, q}` con `p <= q`, ambos primos y `p + q == par`, eligiendo el **menor** primo `p` posible (ej. `descomponer(10)` -> `{3, 7}`, `descomponer(4)` -> `{2, 2}`).
