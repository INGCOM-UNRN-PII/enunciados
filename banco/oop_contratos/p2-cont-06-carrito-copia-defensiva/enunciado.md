# Orden de Compra con Copias Defensivas

Implementá `ItemOrden` y `OrdenCompra` en `ar.unrn` protegiendo la lista interna de ítems contra mutaciones externas.

## Especificación
- `ItemOrden(String producto, int cantidad, long precioUnitarioCentavos)`:
  - `producto` no nulo/vacío, `cantidad > 0`, `precioUnitarioCentavos > 0`.
  - `long subtotalCentavos()`.
- `OrdenCompra(List<ItemOrden> items)`:
  - `items` no nulo y no vacío (si está vacío, `IllegalArgumentException`).
  - Debe realizar **copia defensiva** al construir y devolver una vista inmutable en `items()`.
  - `long totalCentavos()`.
