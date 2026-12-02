## Potencia lenta

Escribir una función que mediante sumas sucesivas, obtenga el valor de potencia entre dos
números enteros.

En el archivo `PotenciaApp`

```java
public static long potencia(short base, short exponente)
```

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: `potencia(2, 3)` con sumas: cada multiplicación por la base es sumar el resultado parcial `base` veces.
type: trace_table
title: "potencia(2, 3) mediante sumas"
operationHeader: Exponente
operations: ["0", "1", "2", "3"]
columns: ["resultado", "como suma"]
rows:
  - [1, "—"]
  - [2, "1 + 1"]
  - [4, "2 + 2"]
  - [8, "4 + 4"]
```

