# MultiMapa Genérico `MultiMapa<K, V>`

Implementá `MultiMapa<K, V>` en `ar.unrn` asociando cada clave a múltiples valores (permitiendo repetidos en orden de inserción):
- `void agregar(K clave, V valor)`
- `List<V> obtener(K clave)` (devuelve lista inmutable; vacía si la clave no existe)
- `boolean eliminar(K clave, V valor)` (elimina la primera ocurrencia; si la clave queda sin valores, la remueve del mapa)
- `Set<K> claves()` (vista inmutable)

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class MultiMapa<K,  V> {
    + agregar(K, V) : void
    + obtener(K) : List<V>
    + eliminar(K, V) : boolean
    + claves() : Set<K>
  }
}
```
