# Recorrido DFS y componentes conexas

Implementá en el paquete `ar.unrn` la clase `AnalizadorComponentes<T>` sobre un grafo no dirigido.

## Requisitos

- `public void agregarVertice(T v)`
- `public void agregarArista(T u, T v)`
- `public java.util.List<T> recorrerDFS(T origen)`: recorrido en profundidad desde `origen`. Lanza `IllegalArgumentException` si `origen` no existe.
- `public java.util.List<java.util.Set<T>> componentesConexas()`: devuelve la lista de componentes conexas del grafo.
- `public int contarComponentes()`
- `public boolean esConexo()`: `true` si el grafo tiene exactamente 1 componente conexa (un grafo vacío se considera no conexo, o `false`).
