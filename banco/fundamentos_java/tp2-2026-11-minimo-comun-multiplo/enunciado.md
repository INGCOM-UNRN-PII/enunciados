## Mínimo Común Múltiplo

Escribir una función que calcule el MCM de dos números basándose en el MCD.

En el archivo `MCMApp`

```java
public static int mcm(int a, int b)
```

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: El MCM sale del MCD: `mcm(a, b) = a / mcd(a, b) · b` (dividir primero evita desbordes).
type: trace_table
title: "mcm(4, 6)"
columns: ["a", "b", "mcd(a, b)", "a / mcd · b"]
rows: [[4, 6, 2, 12]]
```

