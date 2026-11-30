# Índice Invertido `IndiceInvertido<K, V>`

Implementá `IndiceInvertido<K, V>` en `ar.unrn` (`Map<K, Set<V>>`):
- `void indexar(K clave, V valor)`
- `Set<V> buscar(K clave)` (devuelve `Set` inmutable, vacío si no existe)
- `Set<V> buscarTodas(Collection<K> claves)`: devuelve la **intersección** de los conjuntos asociados a todas las claves dadas (si `claves` está vacía, devuelve `Set.of()`).
