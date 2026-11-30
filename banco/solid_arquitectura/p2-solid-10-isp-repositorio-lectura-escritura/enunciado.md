# ISP — Segregación de repositorios en lectura y escritura

Separar las operaciones de lectura de las de escritura evita que un servicio de consulta dependa de métodos de modificación. Implementá esta segregación en `ar.unrn`.

## Especificación

1. `Producto` (record): `(String codigo, String nombre, double precio, int stock)`.
   - Validar en constructor compacto: `codigo` y `nombre` no blancos, `precio >= 0`, `stock >= 0`.

2. `LectorProductos` (interfaz):
   - `Optional<Producto> buscarPorCodigo(String codigo)`
   - `List<Producto> listarTodos()`

3. `EscritorProductos` (interfaz):
   - `void guardar(Producto producto)`
   - `boolean eliminar(String codigo)`

4. `RepositorioProductosMemoria` (implementa `LectorProductos` y `EscritorProductos`).

5. `ServicioCatalogo` (depende **únicamente** de `LectorProductos`):
   - `List<Producto> disponiblesConStock()`: devuelve productos con `stock > 0`.
   - `double valorTotalInventario()`: suma de `precio * stock`.

6. `ServicioInventario` (depende de `LectorProductos` y `EscritorProductos`):
   - `void reponerStock(String codigo, int cantidad)`: suma `cantidad > 0` al stock del producto existente (si no existe, `IllegalStateException`).
