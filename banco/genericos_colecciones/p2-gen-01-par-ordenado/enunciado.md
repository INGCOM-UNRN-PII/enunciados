# Clase Genérica `Par<K, V>`

Implementá `Par<K, V>` inmutable en `ar.unrn`:
- `static <K, V> Par<K, V> de(K primero, V segundo)` (rechaza `null` en ambos con `IllegalArgumentException`).
- `K primero()`, `V segundo()`.
- `Par<V, K> intercambiar()`.
- `equals` y `hashCode`.
