# Pedido Inmutable

Implementá `EstadoPedido` (`PENDIENTE`, `CONFIRMADO`, `CANCELADO`), `ItemPedido` y `PedidoInmutable` en `ar.unrn`.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  enum EstadoPedido {
    PENDIENTE
    CONFIRMADO
    CANCELADO
  }
  class ItemPedido {
    + <<create>> ItemPedido(String, int, long)
    + sku() : String
    + cantidad() : int
    + precioUnitarioCentavos() : long
    + subtotalCentavos() : long
  }
  class PedidoInmutable {
    + <<create>> PedidoInmutable(String, List<ItemPedido>)
    + agregarItem(ItemPedido) : PedidoInmutable
    + confirmar() : PedidoInmutable
    + cancelar() : PedidoInmutable
    + totalCentavos() : long
    + estado() : EstadoPedido
    + items() : List<ItemPedido>
    + id() : String
  }
}
PedidoInmutable ..> EstadoPedido
PedidoInmutable ..> ItemPedido
```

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
