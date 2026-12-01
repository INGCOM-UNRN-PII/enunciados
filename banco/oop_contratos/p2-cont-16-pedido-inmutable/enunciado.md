# Pedido Inmutable

Implementá `EstadoPedido` (`PENDIENTE`, `CONFIRMADO`, `CANCELADO`), `ItemPedido` y `PedidoInmutable` en `ar.unrn`.

## Contratos e invariantes
- `ItemPedido(String sku, int cantidad, long precioUnitarioCentavos)`:
  - `sku` no nulo ni en blanco, `cantidad > 0`, `precioUnitarioCentavos >= 0` (`IllegalArgumentException`).
  - `long subtotalCentavos()`.
- `PedidoInmutable(String id, List<ItemPedido> items)`:
  - `id` no nulo ni en blanco, `items` no nulo ni vacío y sin elementos nulos (`IllegalArgumentException`).
  - Inicia en estado `PENDIENTE` y guarda copia defensiva inmutable de `items`.
- `PedidoInmutable agregarItem(ItemPedido nuevo)`:
  - Solo válido en estado `PENDIENTE` (si no, `IllegalStateException`). `nuevo != null` (`IllegalArgumentException`). Retorna un nuevo `PedidoInmutable` con el ítem agregado.
- `PedidoInmutable confirmar()` y `PedidoInmutable cancelar()`:
  - Solo válidos desde `PENDIENTE` (si no, `IllegalStateException`). Retornan una nueva instancia con el nuevo estado.
- `long totalCentavos()`, `EstadoPedido estado()`, `List<ItemPedido> items()`, `String id()`.
