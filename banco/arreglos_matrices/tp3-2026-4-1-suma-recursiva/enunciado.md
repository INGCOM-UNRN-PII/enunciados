## [4.1] Suma Recursiva

Implementar una función que calcule la suma de los elementos de un arreglo de forma recursiva.

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: La suma recursiva de `{3, 1, 4}`: cada llamada suma su elemento al resultado de sumar el resto; el caso base (sin elementos) devuelve 0.
type: call_tree
title: "suma({3, 1, 4}) recursiva"
showOrder: true
root:
  call: "suma(v, 0)"
  returns: "3 + 5 = 8"
  children:
    - call: "suma(v, 1)"
      returns: "1 + 4 = 5"
      children:
        - call: "suma(v, 2)"
          returns: "4 + 0 = 4"
          children:
            - {call: "suma(v, 3)", returns: "0 (caso base)"}
```

