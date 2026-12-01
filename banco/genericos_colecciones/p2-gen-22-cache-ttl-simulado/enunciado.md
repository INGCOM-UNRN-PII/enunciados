# Caché Genérica con TTL Determinístico

Implementá `CacheExpirable<K, V>` en `ar.unrn` usando un `LongSupplier` inyectable como reloj en milisegundos para testear expiraciones sin `Thread.sleep`.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class CacheExpirable<K,  V> {
    + <<create>> CacheExpirable(LongSupplier)
    + put(K, V, long) : void
    + get(K) : Optional<V>
    + limpiarExpirados() : int
    + size() : int
  }
}
```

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
