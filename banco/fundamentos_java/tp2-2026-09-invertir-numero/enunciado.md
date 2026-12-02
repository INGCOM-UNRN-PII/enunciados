## Invertir número

Implementa una función que reciba un número entero y devuelva el número con sus dígitos en orden inverso.

En el archivo `InvertirApp`

```java
public static long invertir(int numero)
```

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: `invertir(1230)`: se saca el último dígito (`% 10`) y se agrega al invertido (`invertido * 10 + dígito`); el 0 inicial desaparece: 321.
type: trace_table
title: "invertir(1230)"
operationHeader: Vuelta
operations: ["1", "2", "3", "4"]
columns: ["numero", "dígito", "invertido"]
rows: [[1230, 0, 0], [123, 3, 3], [12, 2, 32], [1, 1, 321]]
```

