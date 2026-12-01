# Índice Invertido `IndiceInvertido<K, V>`

Implementá `IndiceInvertido<K, V>` en `ar.unrn` (`Map<K, Set<V>>`):
- `void indexar(K clave, V valor)`
- `Set<V> buscar(K clave)` (devuelve `Set` inmutable, vacío si no existe)
- `Set<V> buscarTodas(Collection<K> claves)`: devuelve la **intersección** de los conjuntos asociados a todas las claves dadas (si `claves` está vacía, devuelve `Set.of()`).

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class IndiceInvertido<K,  V> {
    + indexar(K, V) : void
    + buscar(K) : Set<V>
    + buscarTodas(Collection<K>) : Set<V>
  }
}
```
