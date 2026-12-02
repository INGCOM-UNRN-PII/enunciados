## [2.4] Ordenar

Implementar una función que cree una copia del arreglo, pero ordenado de manera ascendente
empleando el algoritmo de ordenamiento que deseen.

Funcionalidad de librería: [
`Arrays.sort`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Arrays.html#sort(int%5B%5D)).

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: Un algoritmo posible, el de selección: en cada pasada se busca el mínimo de lo que falta ordenar y se lo intercambia con la primera posición sin ordenar.
type: trace_table
title: "Ordenamiento por selección de {5, 2, 9, 1}"
operationHeader: Pasada
operations: ["inicio", "1", "2", "3"]
columns: ["mínimo de lo que falta", "intercambio", "arreglo"]
rows:
  - ["—", "—", "{5, 2, 9, 1}"]
  - [1, "pos 0 ↔ pos 3", "{1, 2, 9, 5}"]
  - [2, "ninguno", "{1, 2, 9, 5}"]
  - [5, "pos 2 ↔ pos 3", "{1, 2, 5, 9}"]
```

