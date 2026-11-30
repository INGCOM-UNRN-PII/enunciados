# Procesador de Pedidos con Notificador Espía (Spy)

Implementá `ProcesadorPedidos` en `ar.unrn` desacoplado de la mensajería mediante la interfaz `Notificador`.

## Especificación
- `Notificador`: `void enviar(String destinatario, String mensaje);`
- `EstadoPedido`: `PENDIENTE`, `CONFIRMADO`, `CANCELADO`.
- `Pedido(String id, String emailCliente, double monto)`:
  - Inicia en estado `PENDIENTE`.
  - `confirmar()` y `cancelar()` validan que el pedido esté `PENDIENTE` (si no, `IllegalStateException`).
- `ProcesadorPedidos(Notificador notificador)`:
  - `confirmar(Pedido pedido)`: confirma el pedido y envía una notificación a `pedido.emailCliente()` con el texto `"Pedido " + pedido.id() + " confirmado por $" + pedido.monto()`.
  - `cancelar(Pedido pedido, String motivo)`: cancela el pedido y envía una notificación con `"Pedido " + pedido.id() + " cancelado: " + motivo`.
