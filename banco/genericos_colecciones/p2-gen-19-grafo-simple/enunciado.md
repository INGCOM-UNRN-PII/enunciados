# Grafo Simple Genérico No Dirigido

Implementá `GrafoSimple<V>` en `ar.unrn` que modele un grafo no dirigido sin lazos ni aristas múltiples.

## Requisitos
- `boolean agregarVertice(V v)`: `v != null` (`IllegalArgumentException`). Retorna `true` si se agregó (no estaba).
- `void agregarArista(V origen, V destino)`:
  - Ambos no nulos y `origen != destino` (sin lazos, `IllegalArgumentException`).
  - Si alguno no existe en el grafo, lanzá `IllegalStateException`.
  - Agrega la arista bidireccional (si ya existía, es idempotente).
- `boolean eliminarArista(V origen, V destino)`: retorna `true` si existía y la elimina.
- `Set<V> adyacentes(V v)`: si `v` no está en el grafo, lanzá `IllegalStateException`. Retorna un `Set<V>` inmutable.
- `int grado(V v)`: cantidad de adyacentes (lanza `IllegalStateException` si `v` no existe).
- `boolean contieneVertice(V v)`, `boolean existeArista(V a, V b)`.
- `List<V> recorridoBfs(V inicio)`: si `inicio` no existe, lanzá `IllegalStateException`. Para determinismo, visitá vecinos en orden de inserción (`LinkedHashSet`).
