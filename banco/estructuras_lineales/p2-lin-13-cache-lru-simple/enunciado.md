# Caché LRU de capacidad fija con lista doble y mapa

Implementá en el paquete `ar.unrn` la clase `CacheLRU<K, V>` con política de reemplazo **Least Recently Used (LRU)** en tiempo O(1) promedio combinando un `HashMap` y una lista doblemente enlazada propia (no uses `LinkedHashMap`).

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: Caché LRU de capacidad 2: `obtener(a)` vuelve a `a` la más reciente, así que al poner `c` se desaloja `b`, la menos usada.
- type: trace_table
  title: "Operaciones sobre una caché de capacidad 2"
  operationHeader: Operación
  operations: ["poner(a, 1)", "poner(b, 2)", "obtener(a)", "poner(c, 3)"]
  columns: ["más reciente → menos reciente", "desalojada"]
  rows:
    - ["a", "—"]
    - ["b a", "—"]
    - ["a b", "—"]
    - ["c a", "b"]
```

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class CacheLRU<K,  V> {
    + <<create>> CacheLRU(int)
    + obtener(K) : Optional<V>
    + poner(K, V) : void
    + contiene(K) : boolean
    + tamanio() : int
  }
}
```

## Requisitos

- `public CacheLRU(int capacidad)`: si `capacidad <= 0`, lanza `IllegalArgumentException`.
- `public Optional<V> obtener(K clave)`: si existe, marca la entrada como la más recientemente usada y devuelve `Optional.of(valor)`; si no existe, devuelve `Optional.empty()`.
- `public void poner(K clave, V valor)`: si `clave == null` o `valor == null`, lanza `IllegalArgumentException`. Si la clave ya existe, actualiza su valor y la mueve al frente como más reciente. Si es nueva y la caché está llena, desaloja la entrada menos recientemente usada antes de insertar.
- `public boolean contiene(K clave)`
- `public int tamanio()`
