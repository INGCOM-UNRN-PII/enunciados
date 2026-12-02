# Caché LRU Genérica `CacheLru<K, V>`

Implementá `CacheLru<K, V>` en `ar.unrn` con política *Least Recently Used* (desaloja la entrada usada hace más tiempo al superar `capacidadMaxima`):
- `CacheLru(int capacidadMaxima)` (`capacidadMaxima >= 1`).
- `void poner(K clave, V valor)` (marca la clave como recientemente usada; si ya estaba llena y es nueva clave, desaloja la menos recientemente usada).
- `Optional<V> obtener(K clave)` (si existe, la marca como recientemente usada y devuelve `Optional.of(valor)`).
- `int tamanio()`.

### 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: Caché LRU de capacidad 2: `obtener(a)` vuelve a `a` la más reciente; al poner `c` se desaloja `b`, la usada hace más tiempo.
type: trace_table
title: "CacheLru(2)"
operationHeader: Operación
operations: ["poner(a, 1)", "poner(b, 2)", "obtener(a)", "poner(c, 3)", "obtener(b)"]
columns: ["menos reciente → más reciente", "devuelve"]
rows:
  - ["a", "—"]
  - ["a b", "—"]
  - ["b a", "Optional[1]"]
  - ["a c (se desalojó b)", "—"]
  - ["a c", "Optional.empty"]
```

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class CacheLru<K,  V> {
    + <<create>> CacheLru(int)
    + poner(K, V) : void
    + obtener(K) : Optional<V>
    + tamanio() : int
  }
}
```
