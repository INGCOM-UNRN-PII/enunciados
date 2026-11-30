# Cola genérica con nodos enlazados

Implementá en el paquete `ar.unrn` la clase `ColaEnlazada<T>` manteniendo referencias al primer y último nodo para garantizar inserción y extracción en O(1).

## Requisitos

- `public ColaEnlazada()`
- `public void encolar(T elemento)`: lanza `IllegalArgumentException` si `elemento == null`.
- `public T desencolar()`: lanza `IllegalStateException` si está vacía.
- `public T frente()`: lanza `IllegalStateException` si está vacía.
- `public boolean estaVacia()`
- `public int tamanio()`
- `public void limpiar()`
