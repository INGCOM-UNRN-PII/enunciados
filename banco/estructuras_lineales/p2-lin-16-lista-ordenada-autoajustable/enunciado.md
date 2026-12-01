# Lista autoajustable con heurística Move-to-Front

Implementá en el paquete `ar.unrn` la clase `ListaAutoajustable<T>` mediante una lista enlazada simple propia que aplique la heurística **Move-to-Front (MTF)**: cada vez que un elemento es encontrado mediante `buscar`, se mueve al inicio de la lista para acelerar futuros accesos.

## Requisitos

- `public void agregar(T elemento)`: inserta el elemento al final de la lista si no está presente (sin duplicados). Si `elemento == null`, lanza `IllegalArgumentException`. Devuelve `void`.
- `public boolean buscar(T elemento)`: busca el elemento; si existe, lo mueve a la primera posición y devuelve `true`; si no existe, devuelve `false`. Si `elemento == null`, lanza `IllegalArgumentException`.
- `public boolean eliminar(T elemento)`: elimina la primera ocurrencia si existe y devuelve `true`, o `false` si no está.
- `public List<T> aLista()`: devuelve una `List<T>` inmutable con el orden actual de los elementos desde el frente hasta el final.
- `public int tamanio()`
