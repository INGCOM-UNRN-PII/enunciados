# Mapa Bidireccional Genérico (`BiMap<K, V>`)

Implementá `BiMap<K, V>` en `ar.unrn` que mantenga una relación biyectiva 1-a-1 entre claves y valores no nulos.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class BiMap<K,  V> {
    + put(K, V) : void
    + getByKey(K) : V
    + getByValue(V) : K
    + removeByKey(K) : V
    + removeByValue(V) : K
    + containsKey(K) : boolean
    + containsValue(V) : boolean
    + size() : int
    + inverse() : BiMap<V, K>
  }
}
```

## Requisitos
- `void put(K clave, V valor)`:
  - `clave != null` y `valor != null` (`IllegalArgumentException`).
  - Si `valor` ya está asociado a **otra** clave distinta, lanzá `IllegalArgumentException`.
  - Si `clave` ya existía asociada a un valor anterior `vOld`, reemplaza la asociación eliminando la inversa de `vOld`.
- `V getByKey(K clave)` y `K getByValue(V valor)`: retornan `null` si no existe.
- `V removeByKey(K clave)` y `K removeByValue(V valor)`: eliminan ambos sentidos y retornan el valor/clave asociado o `null`.
- `boolean containsKey(K clave)`, `boolean containsValue(V valor)`, `int size()`.
- `BiMap<V, K> inverse()`: retorna un **nuevo** `BiMap<V, K>` con claves y valores invertidos.
