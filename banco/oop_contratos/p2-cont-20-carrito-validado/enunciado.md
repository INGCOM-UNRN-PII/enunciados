# Carrito Validado con Tope de Compra

Implementá `ProductoCatalogo` (inmutable) y `CarritoValidado` en `ar.unrn`.

## Contratos e invariantes
- `ProductoCatalogo(String codigo, String nombre, long precioCentavos)`:
  - `codigo` y `nombre` no nulos ni en blanco, `precioCentavos > 0` (`IllegalArgumentException`).
  - `equals` y `hashCode` basados en `codigo`.
- `CarritoValidado(long topeMaximoCentavos, int maxProductosDistintos)`:
  - Ambos `> 0` (`IllegalArgumentException`).
- `void agregar(ProductoCatalogo producto, int cantidad)`:
  - `producto != null`, `cantidad > 0` (`IllegalArgumentException`).
  - Si agregar supera `topeMaximoCentavos` o supera `maxProductosDistintos` (cuando el producto aún no estaba), lanzá `IllegalStateException` sin alterar el carrito.
- `void quitar(String codigo)`: `codigo` no nulo ni en blanco (`IllegalArgumentException`). Si no está en el carrito, lanzá `IllegalStateException`.
- `int cantidadDe(String codigo)`: retorna `0` si no está.
- `long totalCentavos()`.
- `Map<String, Integer> cantidadesPorCodigo()`: retorna copia inmutable.
