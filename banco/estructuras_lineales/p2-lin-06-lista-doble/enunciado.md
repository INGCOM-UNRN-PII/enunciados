# Lista doblemente enlazada con iteración inversa

Implementá en el paquete `ar.unrn` la clase `ListaDoble<T>` utilizando nodos con referencias `anterior` y `siguiente`, manteniendo punteros `cabeza` y `cola`.

## Requisitos

- `public void agregarInicio(T elemento)`
- `public void agregarFin(T elemento)`
- `public T eliminarInicio()`: lanza `IllegalStateException` si está vacía.
- `public T eliminarFin()`: lanza `IllegalStateException` si está vacía.
- `public T obtener(int indice)`: optimizá el recorrido comenzando desde `cabeza` o `cola` según convenga. Lanza `IndexOutOfBoundsException` si el índice es inválido.
- `public java.util.List<T> recorrerAdelante()`
- `public java.util.List<T> recorrerAtras()`
- `public int tamanio()`
- `public boolean estaVacia()`
