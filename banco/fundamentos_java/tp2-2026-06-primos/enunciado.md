## Primos

Escribir una función que indique si un número es primo o no.

En el archivo `PrimoApp`

```java
public static boolean esPrimo(long numero)
```

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: ¿Es primo 29? Alcanza con probar divisores hasta √29 ≈ 5,4: ninguno da resto 0.
type: trace_table
title: "esPrimo(29)"
operationHeader: Divisor
operations: ["2", "3", "4", "5"]
columns: ["29 % divisor", "¿divide?"]
rows: [[1, "no"], [2, "no"], [1, "no"], [4, "no"]]
```

