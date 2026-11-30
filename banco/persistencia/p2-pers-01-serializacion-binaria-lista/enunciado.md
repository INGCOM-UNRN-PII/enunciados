# Serialización binaria de catálogo de productos

Implementá en el paquete `ar.unrn`:

1. `Producto` (implementa `Serializable` con `serialVersionUID`, `String codigo`, `String nombre`, `double precio`, con `equals`/`hashCode` y getters). Si `codigo` o `nombre` son nulos/en blanco o `precio < 0`, lanza `IllegalArgumentException`.
2. `PersistenciaException extends RuntimeException` (provista).
3. `CatalogoBinario`:
   - `public void guardar(Path archivo, List<Producto> productos)`: serializa la lista usando `ObjectOutputStream`. Crea los directorios padres si no existen. Lanza `IllegalArgumentException` si `archivo == null` o `productos == null`.
   - `public List<Producto> cargar(Path archivo)`: deserializa usando `ObjectInputStream`. Si el archivo no existe, devuelve una lista vacía. Si está corrupto o falla la lectura, lanza `PersistenciaException`.
