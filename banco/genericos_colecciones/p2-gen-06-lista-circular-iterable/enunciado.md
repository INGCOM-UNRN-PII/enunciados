# Buffer Circular `BufferFijo<T>` con `Iterable<T>`

Implementá `BufferFijo<T> implements Iterable<T>` en `ar.unrn` con capacidad máxima fija (`capacidad > 0`):
- `void agregar(T elemento)`: agrega el elemento; si el buffer está lleno, sobrescribe el más antiguo.
- `int tamanio()`: cantidad actual de elementos (`<= capacidad`).
- `Iterator<T> iterator()`: recorre los elementos desde el más antiguo al más reciente, lanzando `NoSuchElementException` si no hay más elementos.
