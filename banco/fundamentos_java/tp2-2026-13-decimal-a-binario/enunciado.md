## Decimal a Binario

Escribir una función que convierta un número entero positivo a su representación binaria en formato `String`, sin usar
`Integer.toBinaryString()`.

En el archivo `BinarioApp`

```java
public static String aBinario(int numero)
```

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: `aBinario(13)`: divisiones sucesivas por 2; los restos, leídos de abajo hacia arriba, forman `1101`.
type: trace_table
title: "aBinario(13)"
operationHeader: División
operations: ["1", "2", "3", "4"]
columns: ["numero", "numero % 2", "numero / 2"]
rows: [[13, 1, 6], [6, 0, 3], [3, 1, 1], [1, 1, 0]]
```

