# Caché LRU Genérica `CacheLru<K, V>`

Implementá `CacheLru<K, V>` en `ar.unrn` con política *Least Recently Used* (desaloja la entrada usada hace más tiempo al superar `capacidadMaxima`):
- `CacheLru(int capacidadMaxima)` (`capacidadMaxima >= 1`).
- `void poner(K clave, V valor)` (marca la clave como recientemente usada; si ya estaba llena y es nueva clave, desaloja la menos recientemente usada).
- `Optional<V> obtener(K clave)` (si existe, la marca como recientemente usada y devuelve `Optional.of(valor)`).
- `int tamanio()`.
