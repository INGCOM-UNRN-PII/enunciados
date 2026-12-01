# Cola FIFO implementada con dos pilas

Implementá en el paquete `ar.unrn` la clase genérica `ColaConDosPilas<T>` que modele una cola FIFO utilizando internamente únicamente dos pilas (`ArrayDeque<T>` usadas exclusivamente con operaciones de pila `push`, `pop`, `peek`, `isEmpty`).

## Requisitos

- `public void encolar(T elemento)`: agrega un elemento al final de la cola. Si `elemento == null`, lanza `IllegalArgumentException`.
- `public T desencolar()`: extrae y devuelve el elemento del frente. Si la cola está vacía, lanza `NoSuchElementException`.
- `public T frente()`: devuelve sin extraer el elemento del frente. Si está vacía, lanza `NoSuchElementException`.
- `public boolean estaVacia()`: indica si la cola no tiene elementos.
- `public int tamanio()`: devuelve la cantidad de elementos almacenados.

## Restricción de complejidad

La operación `desencolar()` debe tener costo **O(1) amortizado**, transfiriendo elementos de la pila de entrada a la pila de salida únicamente cuando la pila de salida esté vacía.
