# Caché Genérica con TTL Determinístico

Implementá `CacheExpirable<K, V>` en `ar.unrn` usando un `LongSupplier` inyectable como reloj en milisegundos para testear expiraciones sin `Thread.sleep`.

## Requisitos
- Constructor `CacheExpirable(LongSupplier relojMillis)`: `relojMillis != null` (`IllegalArgumentException`).
- `void put(K clave, V valor, long ttlMillis)`:
  - `clave != null`, `valor != null`, `ttlMillis > 0` (`IllegalArgumentException`).
  - Expira cuando `relojMillis.getAsLong() >= tiempoCreacion + ttlMillis`.
- `Optional<V> get(K clave)`:
  - `clave != null` (`IllegalArgumentException`).
  - Si no existe o está expirada (en cuyo caso la elimina), retorna `Optional.empty()`.
- `int limpiarExpirados()`: elimina todas las entradas expiradas y retorna cuántas eliminó.
- `int size()`: retorna la cantidad de entradas vigentes (limpiando expirados o filtrando).
