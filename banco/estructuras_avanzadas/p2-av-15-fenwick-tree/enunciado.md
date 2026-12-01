# Fenwick Tree (Binary Indexed Tree) para sumas de rango

Implementá en el paquete `ar.unrn` la clase `FenwickTree` para soportar actualizaciones puntuales y consultas de suma de prefijo y rango en tiempo **O(log n)** usando índices 0-based en la API pública.

## Requisitos

- `public FenwickTree(int n)`: crea un árbol para `n` elementos inicializados en `0`. Si `n <= 0`, lanza `IllegalArgumentException`.
- `public FenwickTree(int[] valoresIniciales)`: construye el árbol a partir de los valores dados. Si `valoresIniciales == null || valoresIniciales.length == 0`, lanza `IllegalArgumentException`.
- `public void sumarEn(int indice, long delta)`: suma `delta` a la posición `indice` (`0 <= indice < n`).
- `public long sumaPrefijo(int hasta)`: devuelve la suma de `0` a `hasta` inclusive (`0 <= hasta < n`).
- `public long sumaRango(int desde, int hasta)`: devuelve la suma en `[desde, hasta]` inclusive. Si `desde < 0 || hasta >= n || desde > hasta`, lanza `IllegalArgumentException`.
