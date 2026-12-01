# OCP + DIP — Catálogo con estrategia de caché intercambiable

Diseñá en `ar.unrn` un servicio de consulta de productos que utilice una abstracción de caché intercambiable (en memoria o deshabilitada) sobre un origen de datos.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  interface OrigenProductos {
    + buscarNombre(String) : Optional<String>
  }
  interface ProveedorCache<K,  V> {
    + obtener(K) : Optional<V>
    + guardar(K, V) : void
    + invalidar(K) : void
  }
  class CacheDeshabilitada<K,  V> {
    + obtener(K) : Optional<V>
    + guardar(K, V) : void
    + invalidar(K) : void
  }
  class CacheMemoria<K,  V> {
    + obtener(K) : Optional<V>
    + guardar(K, V) : void
    + invalidar(K) : void
  }
  class CatalogoProductos {
    + <<create>> CatalogoProductos(OrigenProductos, ProveedorCache<String, String>)
    + obtenerNombre(String) : Optional<String>
    + invalidarSku(String) : void
  }
}
ProveedorCache <|.. CacheDeshabilitada
ProveedorCache <|.. CacheMemoria
CatalogoProductos ..> OrigenProductos
CatalogoProductos ..> ProveedorCache
```

## Especificación

1. `ProveedorCache<K, V>` (interfaz):
   - `Optional<V> obtener(K clave)`
   - `void guardar(K clave, V valor)`
   - `void invalidar(K clave)`
2. `CacheMemoria<K, V>` (implementa `ProveedorCache<K, V>`).
3. `CacheDeshabilitada<K, V>` (implementa `ProveedorCache<K, V>`): nunca almacena ni devuelve hits.
4. `OrigenProductos` (interfaz): `Optional<String> buscarNombre(String sku)`.
5. `CatalogoProductos`:
   - Constructor `CatalogoProductos(OrigenProductos origen, ProveedorCache<String, String> cache)`.
   - `Optional<String> obtenerNombre(String sku)`: consulta primero la caché; si no está, consulta el origen y si existe lo guarda en caché antes de devolverlo.
   - `void invalidarSku(String sku)`: invalida en la caché.
