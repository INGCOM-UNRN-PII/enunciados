## Fibonacci

Escribir una función que devuelva el n-esimo término de la sucesión de Fibonacci.

Recuerden que la sucesión se compone de la suma de los últimos dos términos. De esta manera,
el primer término vale cero y el segundo uno.

En el archivo `FibonacciApp`

```java
public static long fibonacci(int termino)
```

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: Los primeros términos: cada uno es la suma de los dos anteriores; el término 0 vale 0 y el 1 vale 1, así que `fibonacci(7)` es 13.
type: array
title: "Sucesión de Fibonacci, términos 0 a 7"
values: [0, 1, 1, 2, 3, 5, 8, 13]
pointers: "anterior:5, actual:6"
```

