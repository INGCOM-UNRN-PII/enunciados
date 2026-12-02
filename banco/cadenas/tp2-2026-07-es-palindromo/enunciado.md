## ¿Es Palindromo?

Escribir una función que indique si una cadena es palindromo o no.

**Sin utilizar las funciones de la libreria** Empleen `charAt`.

En el archivo `PalindromoApp`

```java
public static boolean esPalindromo(String cadena)
```

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: Dos índices que avanzan desde los extremos hacia el centro: mientras `charAt(i) == charAt(j)` sigue; si alguna vez difieren, no es palíndromo.
type: array
title: "\"reconocer\": se compara charAt(i) con charAt(j)"
values: ["r", "e", "c", "o", "n", "o", "c", "e", "r"]
pointers: "i:1, j:7"
```

