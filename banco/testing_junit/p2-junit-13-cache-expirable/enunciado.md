# Caché Expirable Testeable

Implementá `CacheExpirable<K, V>` en `ar.unrn` usando `Reloj` (`Instant ahora();`) y un `Duration ttl` fijo.

## Reglas
- `CacheExpirable(Duration ttl, Reloj reloj)`: `ttl` debe ser positivo (`!ttl.isNegative() && !ttl.isZero()`).
- `void guardar(K clave, V valor)`: guarda el valor con expiración `reloj.ahora().plus(ttl)`.
- `Optional<V> obtener(K clave)`:
  - Si no existe o `reloj.ahora()` es igual o posterior a la expiración (`!ahora.isBefore(expiraEn)`), la elimina y devuelve `Optional.empty()`.
  - Caso contrario devuelve `Optional.of(valor)`.
