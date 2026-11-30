# Montículo binario mínimo (Min-Heap)

Implementá en el paquete `ar.unrn` la clase `MinHeap<T extends Comparable<T>>` respaldada por un `ArrayList<T>` (sin usar `PriorityQueue`).

## Requisitos

- `public MinHeap()`
- `public MinHeap(java.util.List<T> elementos)`: construye el heap en O(n) (heapify bottom-up). Lanza `IllegalArgumentException` si la lista es nula o contiene elementos nulos.
- `public void insertar(T elemento)`: inserta y reestablece la propiedad de heap en O(log n). Lanza `IllegalArgumentException` si `elemento == null`.
- `public T extraerMinimo()`: remueve y devuelve el mínimo en O(log n). Lanza `IllegalStateException` si está vacío.
- `public T verMinimo()`: devuelve el mínimo en O(1). Lanza `IllegalStateException` si está vacío.
- `public int tamanio()`
- `public boolean estaVacio()`
