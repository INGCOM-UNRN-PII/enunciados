# Cola de Prioridad Genérica `ColaPrioridad<T>`

Implementá `ColaPrioridad<T>` en `ar.unrn` recibiendo un `Comparator<? super T>` en el constructor:
- `void encolar(T elemento)` (no permite `null`).
- `T desencolar()` (lanza `NoSuchElementException` si está vacía).
- `T siguiente()` (lanza `NoSuchElementException` si está vacía).
- `boolean estaVacia()` y `int tamanio()`.
