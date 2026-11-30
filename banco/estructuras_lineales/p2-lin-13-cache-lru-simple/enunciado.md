# Caché LRU de capacidad fija con lista doble y mapa

Implementá en el paquete `ar.unrn` la clase `CacheLRU<K, V>` con política de reemplazo **Least Recently Used (LRU)** en tiempo O(1) promedio combinando un `HashMap` y una lista doblemente enlazada propia (no uses `LinkedHashMap`).

## Requisitos

- `public CacheLRU(int capacidad)`: si `capacidad <= 0`, lanza `IllegalArgumentException`.
- `public Optional<V> obtener(K clave)`: si existe, marca la entrada como la más recientemente usada y devuelve `Optional.of(valor)`; si no existe, devuelve `Optional.empty()`.
- `public void poner(K clave, V valor)`: si `clave == null` o `valor == null`, lanza `IllegalArgumentException`. Si la clave ya existe, actualiza su valor y la mueve al frente como más reciente. Si es nueva y la caché está llena, desaloja la entrada menos recientemente usada antes de insertar.
- `public boolean contiene(K clave)`
- `public int tamanio()`
