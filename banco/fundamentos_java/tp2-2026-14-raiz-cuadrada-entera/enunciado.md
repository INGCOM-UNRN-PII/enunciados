## Raíz cuadrada entera

Escribir una función que obtenga la parte entera de la raíz cuadrada de un número empleando aproximaciones o restas
sucesivas.

En el archivo `RaizApp`

```java
public static int raizCuadrada(int numero)
```

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: Raíz entera de 30 restando impares sucesivos (1 + 3 + 5 + … = k²): se pueden restar 5 antes de quedar negativo, así que la raíz entera es 5.
type: trace_table
title: "raizCuadrada(30) restando impares"
operationHeader: Resta
operations: ["1", "2", "3", "4", "5", "6"]
columns: ["impar", "restante", "¿se puede?"]
rows:
  - [1, 29, "sí"]
  - [3, 26, "sí"]
  - [5, 21, "sí"]
  - [7, 14, "sí"]
  - [9, 5, "sí"]
  - [11, -6, "no → raíz = 5"]
```

