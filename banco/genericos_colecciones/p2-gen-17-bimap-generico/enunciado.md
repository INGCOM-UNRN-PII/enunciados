# Mapa Bidireccional Genérico (`BiMap<K, V>`)

Implementá `BiMap<K, V>` en `ar.unrn` que mantenga una relación biyectiva 1-a-1 entre claves y valores no nulos.

## Requisitos
- `void put(K clave, V valor)`:
  - `clave != null` y `valor != null` (`IllegalArgumentException`).
  - Si `valor` ya está asociado a **otra** clave distinta, lanzá `IllegalArgumentException`.
  - Si `clave` ya existía asociada a un valor anterior `vOld`, reemplaza la asociación eliminando la inversa de `vOld`.
- `V getByKey(K clave)` y `K getByValue(V valor)`: retornan `null` si no existe.
- `V removeByKey(K clave)` y `K removeByValue(V valor)`: eliminan ambos sentidos y retornan el valor/clave asociado o `null`.
- `boolean containsKey(K clave)`, `boolean containsValue(V valor)`, `int size()`.
- `BiMap<V, K> inverse()`: retorna un **nuevo** `BiMap<V, K>` con claves y valores invertidos.
