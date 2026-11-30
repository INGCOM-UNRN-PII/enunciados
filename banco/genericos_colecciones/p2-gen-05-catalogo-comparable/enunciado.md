# Catálogo Ordenable

Implementá `Producto` (`Comparable<Producto>` por `codigo` ascendente) y `Catalogo` en `ar.unrn`:
- `Producto(String codigo, String nombre, double precio)`: `codigo` y `nombre` obligatorios, `precio > 0`.
- `Catalogo`:
  - `void agregar(Producto p)`
  - `List<Producto> ordenadosPorCodigo()` (orden natural)
  - `List<Producto> ordenadosPorPrecioAscLuegoNombre()` (usando `Comparator`)
