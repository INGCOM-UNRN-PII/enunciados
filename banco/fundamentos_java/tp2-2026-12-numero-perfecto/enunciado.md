## Número Perfecto

Escribir una función que determine si un número es perfecto (la suma de sus divisores propios, excluyéndolo a él mismo,
es igual al número).

En el archivo `PerfectoApp`

```java
public static boolean esPerfecto(int numero)
```

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: 28 es perfecto: la suma de sus divisores propios (sin el 28) da 28.
type: trace_table
title: "esPerfecto(28)"
operationHeader: Divisor
operations: ["1", "2", "4", "7", "14"]
columns: ["suma acumulada"]
rows: [[1], [3], [7], [14], [28]]
```

