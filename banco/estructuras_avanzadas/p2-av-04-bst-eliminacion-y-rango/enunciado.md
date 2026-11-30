# Eliminación de nodos y búsqueda por rango en BST

Implementá en el paquete `ar.unrn` la clase `ArbolRangoBST<T extends Comparable<T>>` soportando eliminación de nodos (hoja, un hijo, dos hijos usando sucesor inorden) y consulta eficiente por rango cerrado `[desde, hasta]`.

## Requisitos

- `public void insertar(T valor)`
- `public boolean eliminar(T valor)`: elimina `valor` si existe y devuelve `true`; devuelve `false` si no existe (o si `valor == null`).
- `public boolean contiene(T valor)`
- `public java.util.List<T> enRango(T desde, T hasta)`: devuelve en orden ascendente todos los elementos `x` tales que `desde <= x <= hasta`. Si `desde == null` o `hasta == null` o `desde.compareTo(hasta) > 0`, lanza `IllegalArgumentException`.
- `public java.util.List<T> inorden()`
