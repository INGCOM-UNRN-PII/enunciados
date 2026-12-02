# Búsqueda Binaria y Primer Índice

Implementá en el paquete `ar.unrn` la clase `BusquedaBinaria` con:
- `public static int buscar(int[] ordenado, int objetivo)`
- `public static int primerIndice(int[] ordenado, int objetivo)`

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: `primerIndice` sobre un arreglo con el 5 repetido: al encontrarlo no se detiene, sigue buscando a la izquierda (`hi = mid − 1`) para quedarse con la primera aparición.
- type: array
  title: "ordenado, objetivo 5"
  values: [1, 3, 5, 5, 5, 8, 9, 12]
  pointers: "lo:0, mid:3, hi:7"
- type: trace_table
  title: "primerIndice(ordenado, 5)"
  operationHeader: Paso
  operations: ["1", "2", "3"]
  columns: ["lo", "hi", "mid", "ordenado[mid]", "decisión", "encontrado"]
  rows:
    - [0, 7, 3, 5, "igual: hi = 2", 3]
    - [0, 2, 1, 3, "menor: lo = 2", 3]
    - [2, 2, 2, 5, "igual: hi = 1", 2]
```

## Reglas
- Si `ordenado == null` o no está ordenado de forma no decreciente (`ordenado[i] > ordenado[i+1]`), lanza `IllegalArgumentException`.
- Si `ordenado` está vacío o no contiene `objetivo`, ambos métodos retornan `-1`.
- `buscar` retorna cualquier índice válido donde aparezca `objetivo`.
- `primerIndice` retorna el **menor** índice donde aparece `objetivo` (usando búsqueda binaria $O(\log n)$).
