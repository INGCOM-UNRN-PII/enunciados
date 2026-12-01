# Clase Genérica `Par<K, V>`

Implementá `Par<K, V>` inmutable en `ar.unrn`:
- `static <K, V> Par<K, V> de(K primero, V segundo)` (rechaza `null` en ambos con `IllegalArgumentException`).
- `K primero()`, `V segundo()`.
- `Par<V, K> intercambiar()`.
- `equals` y `hashCode`.

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class Par<K,  V> {
    + {static} <K, V> de(K, V) : Par<K, V>
    + primero() : K
    + segundo() : V
    + intercambiar() : Par<V, K>
  }
}
```
