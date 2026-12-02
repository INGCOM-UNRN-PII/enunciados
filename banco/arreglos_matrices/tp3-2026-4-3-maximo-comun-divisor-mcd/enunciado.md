## [4.3] Máximo Común Divisor (MCD)

Implementar una función que encuentre el MCD de todos los números contenidos en un arreglo utilizando el algoritmo de
Euclides.

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: El MCD de todo el arreglo se acumula de a pares, con Euclides: `mcd(mcd(mcd(12, 18), 24), 30)`.
type: trace_table
title: "MCD de {12, 18, 24, 30}"
operationHeader: i
operations: ["1", "2", "3"]
columns: ["acumulado", "v[i]", "mcd(acumulado, v[i])"]
rows:
  - [12, 18, 6]
  - [6, 24, 6]
  - [6, 30, 6]
```

