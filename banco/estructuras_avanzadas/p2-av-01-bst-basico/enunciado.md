# Árbol Binario de Búsqueda: inserción, búsqueda y recorridos

Implementá en el paquete `ar.unrn` la clase `ArbolBST<T extends Comparable<T>>` con inserción sin duplicados, búsqueda y los tres recorridos en profundidad clásicos.

## Requisitos

- `public boolean insertar(T valor)`: inserta `valor` y devuelve `true` si se agregó, o `false` si ya existía. Lanza `IllegalArgumentException` si `valor == null`.
- `public boolean contiene(T valor)`: devuelve `true` si `valor` está en el árbol; `false` si no está (o si `valor == null`).
- `public T minimo()`: devuelve el menor elemento. Lanza `IllegalStateException` si el árbol está vacío.
- `public T maximo()`: devuelve el mayor elemento. Lanza `IllegalStateException` si el árbol está vacío.
- `public java.util.List<T> inorden()`
- `public java.util.List<T> preorden()`
- `public java.util.List<T> postorden()`
- `public int tamanio()`
- `public boolean estaVacio()`
