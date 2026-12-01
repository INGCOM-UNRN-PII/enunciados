# Ancestro común más bajo (LCA) y distancia en BST

Implementá en el paquete `ar.unrn` la clase `ArbolBstLca<T extends Comparable<T>>` con inserción en un Árbol Binario de Búsqueda (sin duplicados) y cálculo del **Ancestro Común Más Bajo (LCA)** y la **distancia en aristas** entre dos claves existentes.

## Requisitos

- `public void insertar(T valor)`: si `valor == null`, lanza `IllegalArgumentException`. Si ya existe, no hace nada.
- `public boolean contiene(T valor)`
- `public T lca(T a, T b)`: devuelve el valor del ancestro común más bajo de `a` y `b`. Si `a == null`, `b == null`, o alguno no pertenece al árbol, lanza `NoSuchElementException` (o `IllegalArgumentException` si es `null`).
- `public int distancia(T a, T b)`: devuelve la cantidad de aristas en el camino único entre `a` y `b` dentro del BST. Si alguno no existe, lanza `NoSuchElementException` (o `IllegalArgumentException` si es `null`).
