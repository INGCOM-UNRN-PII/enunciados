# OCP + DIP — Catálogo con estrategia de caché intercambiable

Diseñá en `ar.unrn` un servicio de consulta de productos que utilice una abstracción de caché intercambiable (en memoria o deshabilitada) sobre un origen de datos.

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
