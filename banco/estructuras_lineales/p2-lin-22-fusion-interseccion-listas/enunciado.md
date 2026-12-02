# Fusión e intersección de listas ordenadas

Implementá en el paquete `ar.unrn` la clase utilitaria `OperacionesListasOrdenadas` con dos métodos estáticos que operen en tiempo **O(n + m)** usando técnica de dos punteros sobre listas ordenadas ascendentemente (no uses `Set` ni `sort`):

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: Intersección con dos punteros sobre `a = [1, 3, 5, 7]` y `b = [3, 4, 5, 8]`: avanza el que apunta al menor; si son iguales, el valor va al resultado y avanzan los dos.
type: trace_table
title: "interseccion(a, b)"
operationHeader: Paso
operations: ["1", "2", "3", "4", "5"]
columns: ["i", "j", "a[i] vs b[j]", "resultado"]
rows:
  - [0, 0, "1 < 3: avanza i", "[]"]
  - [1, 0, "3 = 3: se agrega", "[3]"]
  - [2, 1, "5 > 4: avanza j", "[3]"]
  - [2, 2, "5 = 5: se agrega", "[3, 5]"]
  - [3, 3, "7 < 8: avanza i (fin de a)", "[3, 5]"]
```

## Requisitos

- `public static <T extends Comparable<T>> List<T> fusionarSinDuplicados(List<T> a, List<T> b)`: devuelve una nueva lista ordenada con todos los elementos de `a` y `b` sin duplicados.
- `public static <T extends Comparable<T>> List<T> interseccion(List<T> a, List<T> b)`: devuelve una nueva lista ordenada con los elementos comunes a `a` y `b` sin duplicados.
- Si `a == null` o `b == null`, lanza `IllegalArgumentException`.
