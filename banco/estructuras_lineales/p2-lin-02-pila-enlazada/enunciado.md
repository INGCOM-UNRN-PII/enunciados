# Pila genérica con nodos enlazados

Implementá en el paquete `ar.unrn` la clase `PilaEnlazada<T>` utilizando nodos simplemente enlazados (sin usar colecciones de `java.util`).

## Requisitos

- `public PilaEnlazada()`
- `public void apilar(T elemento)`: agrega en la cima en O(1). Lanza `IllegalArgumentException` si `elemento == null`.
- `public T desapilar()`: quita y retorna el elemento de la cima en O(1). Lanza `IllegalStateException` si está vacía.
- `public T cima()`: retorna el elemento de la cima sin quitarlo. Lanza `IllegalStateException` si está vacía.
- `public boolean estaVacia()`
- `public int tamanio()`
- `public void limpiar()`: vacía la pila dejando el tamaño en 0.
