# Búsqueda Binaria y Primer Índice

Implementá en el paquete `ar.unrn` la clase `BusquedaBinaria` con:
- `public static int buscar(int[] ordenado, int objetivo)`
- `public static int primerIndice(int[] ordenado, int objetivo)`

## Reglas
- Si `ordenado == null` o no está ordenado de forma no decreciente (`ordenado[i] > ordenado[i+1]`), lanza `IllegalArgumentException`.
- Si `ordenado` está vacío o no contiene `objetivo`, ambos métodos retornan `-1`.
- `buscar` retorna cualquier índice válido donde aparezca `objetivo`.
- `primerIndice` retorna el **menor** índice donde aparece `objetivo` (usando búsqueda binaria $O(\log n)$).
