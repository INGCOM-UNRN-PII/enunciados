# Carrito de compras con promociones combinables (Strategy)

Implementá en el paquete `ar.unrn` un carrito de compras con patrón **Strategy** para promociones:

- `ItemCarrito(String codigo, String categoria, double precioUnitario, int cantidad)`
- `Promocion` (interfaz funcional): `double calcularDescuento(List<ItemCarrito> items)`
- Implementaciones de `Promocion`:
  - `DescuentoPorcentajeCategoria(String categoria, double porcentaje)`: aplica `porcentaje` (0 < p <= 100) sobre el subtotal de esa categoría.
  - `PromocionDosPorUno(String codigoProducto)`: cada 2 unidades de ese producto, descuenta 1 unidad (`(cantidad / 2) * precioUnitario`).
- `CarritoCompras`:
  - `void agregarItem(ItemCarrito item)`
  - `void agregarPromocion(Promocion promo)`
  - `double subtotalBruto()`
  - `double totalAPagar()`: devuelve `max(0.0, subtotalBruto() - sumaDeDescuentos)`.
