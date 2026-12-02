## Máximo Común Divisor

Escribir una función que calcule el MCD de dos números utilizando el algoritmo de Euclides.

En el archivo `MCDApp`

```java
public static int mcd(int a, int b)
```

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: Algoritmo de Euclides para `mcd(48, 18)`: se reemplaza `(a, b)` por `(b, a % b)` hasta que el resto es 0; el MCD es el último divisor, 6.
type: trace_table
title: "mcd(48, 18)"
operationHeader: Paso
operations: ["1", "2", "3"]
columns: ["a", "b", "a % b"]
rows: [[48, 18, 12], [18, 12, 6], [12, 6, 0]]
```

