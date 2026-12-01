# Cola Genérica con Capacidad Limitada

Implementá `ColaLimitada<T>` en `ar.unrn` que implemente `Iterable<T>` en orden FIFO.

## Requisitos
- Constructor `ColaLimitada(int capacidad)`: `capacidad > 0` (`IllegalArgumentException`).
- `boolean offer(T elemento)`: `elemento != null` (`IllegalArgumentException`). Si está llena, retorna `false`; si no, encola y retorna `true`.
- `void add(T elemento)`: como `offer`, pero si está llena lanzá `IllegalStateException`.
- `T poll()`: desencola y retorna el primero, o `null` si está vacía.
- `T peek()`: retorna el primero sin quitarlo, o `null` si está vacía.
- `boolean isEmpty()`, `boolean isFull()`, `int size()`, `int capacidad()`.
- `Iterator<T> iterator()`: recorre en orden FIFO sin modificar la cola.
