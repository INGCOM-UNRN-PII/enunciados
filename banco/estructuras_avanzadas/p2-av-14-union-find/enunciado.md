# Union-Find (Disjoint Set) con compresión de caminos y rango

Implementá en el paquete `ar.unrn` la clase `UnionFind` sobre `n` elementos numerados de `0` a `n - 1`, usando **path compression** en `encontrar` y **unión por rango** en `unir`.

## Requisitos

- `public UnionFind(int n)`: si `n <= 0`, lanza `IllegalArgumentException`. Inicializa `n` conjuntos disjuntos.
- `public int encontrar(int x)`: devuelve el representante del conjunto de `x`. Si `x < 0 || x >= n`, lanza `IllegalArgumentException`.
- `public boolean unir(int a, int b)`: une los conjuntos de `a` y `b`; devuelve `true` si estaban separados y se unieron, o `false` si ya pertenecían al mismo conjunto.
- `public boolean conectados(int a, int b)`: indica si `a` y `b` están en el mismo conjunto.
- `public int cantidadComponentes()`: devuelve la cantidad actual de conjuntos disjuntos.
