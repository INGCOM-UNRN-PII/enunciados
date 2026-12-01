# Caché Expirable Testeable

Implementá `CacheExpirable<K, V>` en `ar.unrn` usando `Reloj` (`Instant ahora();`) y un `Duration ttl` fijo.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  interface Reloj {
    + ahora() : Instant
  }
  class CacheExpirable<K,  V> {
    + <<create>> CacheExpirable(Duration, Reloj)
    + guardar(K, V) : void
    + obtener(K) : Optional<V>
  }
}
CacheExpirable ..> Reloj
```

## Reglas
- `CacheExpirable(Duration ttl, Reloj reloj)`: `ttl` debe ser positivo (`!ttl.isNegative() && !ttl.isZero()`).
- `void guardar(K clave, V valor)`: guarda el valor con expiración `reloj.ahora().plus(ttl)`.
- `Optional<V> obtener(K clave)`:
  - Si no existe o `reloj.ahora()` es igual o posterior a la expiración (`!ahora.isBefore(expiraEn)`), la elimina y devuelve `Optional.empty()`.
  - Caso contrario devuelve `Optional.of(valor)`.
