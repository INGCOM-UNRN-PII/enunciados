# Fusión e intersección de listas ordenadas

Implementá en el paquete `ar.unrn` la clase utilitaria `OperacionesListasOrdenadas` con dos métodos estáticos que operen en tiempo **O(n + m)** usando técnica de dos punteros sobre listas ordenadas ascendentemente (no uses `Set` ni `sort`):

## Requisitos

- `public static <T extends Comparable<T>> List<T> fusionarSinDuplicados(List<T> a, List<T> b)`: devuelve una nueva lista ordenada con todos los elementos de `a` y `b` sin duplicados.
- `public static <T extends Comparable<T>> List<T> interseccion(List<T> a, List<T> b)`: devuelve una nueva lista ordenada con los elementos comunes a `a` y `b` sin duplicados.
- Si `a == null` o `b == null`, lanza `IllegalArgumentException`.
