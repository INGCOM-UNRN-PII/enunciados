# Verificador de grafo bipartito mediante 2-coloreo

Implementá en el paquete `ar.unrn` la clase `VerificadorBipartito` para un grafo no dirigido de `n` vértices (`0` a `n - 1`, posiblemente disconexo).

## Requisitos

- `public VerificadorBipartito(int vertices)`: si `vertices <= 0`, lanza `IllegalArgumentException`.
- `public void agregarArista(int u, int v)`: agrega arista no dirigida entre `u` y `v`. Valida rango `[0, vertices - 1]`.
- `public boolean esBipartito()`: devuelve `true` si el grafo admite un 2-coloreo válido (equivalente a no contener ciclos impares), o `false` en caso contrario.
