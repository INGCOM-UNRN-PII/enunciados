# Fusión de Arreglos Ordenados

Implementá en el paquete `ar.unrn` la clase `MergeArreglos` con:
- `public static int[] combinarOrdenados(int[] a, int[] b)`
- `public static int[] combinarSinDuplicados(int[] a, int[] b)`

## Reglas
- `a` y `b` no pueden ser `null` y deben estar ordenados en forma no decreciente. Si no, lanza `IllegalArgumentException`.
- `combinarOrdenados` retorna un nuevo arreglo ordenado con todos los elementos de `a` y `b` (incluyendo repeticiones).
- `combinarSinDuplicados` retorna un nuevo arreglo ordenado sin elementos repetidos.
