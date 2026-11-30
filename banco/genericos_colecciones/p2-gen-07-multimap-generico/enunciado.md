# MultiMapa Genérico `MultiMapa<K, V>`

Implementá `MultiMapa<K, V>` en `ar.unrn` asociando cada clave a múltiples valores (permitiendo repetidos en orden de inserción):
- `void agregar(K clave, V valor)`
- `List<V> obtener(K clave)` (devuelve lista inmutable; vacía si la clave no existe)
- `boolean eliminar(K clave, V valor)` (elimina la primera ocurrencia; si la clave queda sin valores, la remueve del mapa)
- `Set<K> claves()` (vista inmutable)
