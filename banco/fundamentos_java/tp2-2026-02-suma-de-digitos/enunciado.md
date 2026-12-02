## Suma de dígitos

Implementa una función que calcule la suma de los dígitos de un número entero positivo pasado como
parámetro.

En el archivo `DigitosApp`

```java
public static long sumaDigitos(int numero)
```

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: `sumaDigitos(4073)`: el último dígito es `numero % 10` y se descarta con `numero / 10`.
type: trace_table
title: "sumaDigitos(4073)"
operationHeader: Vuelta
operations: ["1", "2", "3", "4"]
columns: ["numero", "numero % 10", "suma"]
rows:
  - [4073, 3, 3]
  - [407, 7, 10]
  - [40, 0, 10]
  - [4, 4, 14]
```

