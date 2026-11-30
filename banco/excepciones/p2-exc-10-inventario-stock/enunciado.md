# Control de inventario con excepciones de stock

Implementá en el paquete `ar.unrn`:

1. `ProductoNoEncontradoException` (unchecked) y `StockInsuficienteException` (checked, con `disponible()` y `solicitado()`).
2. `Inventario` con:
   - `public void agregar(String sku, int cantidad)` (`sku` no nulo/blanco, `cantidad > 0`; suma al stock existente).
   - `public void descontar(String sku, int cantidad) throws StockInsuficienteException` (`cantidad > 0`; si `sku` no existe -> `ProductoNoEncontradoException`; si `cantidad > disponible` -> `StockInsuficienteException`).
   - `public int stockDe(String sku)` (si no existe -> `ProductoNoEncontradoException`).
