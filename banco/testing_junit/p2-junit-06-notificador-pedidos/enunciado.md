# Procesador de Pedidos con Notificador Espía (Spy)

Implementá `ProcesadorPedidos` en `ar.unrn` desacoplado de la mensajería mediante la interfaz `Notificador`.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  interface Notificador {
    + enviar(String, String) : void
  }
  enum EstadoPedido {
    PENDIENTE
    CONFIRMADO
    CANCELADO
  }
  class Pedido {
    + <<create>> Pedido(String, String, double)
    + id() : String
    + emailCliente() : String
    + monto() : double
    + estado() : EstadoPedido
    + confirmar() : void
    + cancelar() : void
  }
  class ProcesadorPedidos {
    + <<create>> ProcesadorPedidos(Notificador)
    + confirmar(Pedido) : void
    + cancelar(Pedido, String) : void
  }
}
Pedido ..> EstadoPedido
ProcesadorPedidos ..> Notificador
ProcesadorPedidos ..> Pedido
```

## Especificación
- `Notificador`: `void enviar(String destinatario, String mensaje);`
- `EstadoPedido`: `PENDIENTE`, `CONFIRMADO`, `CANCELADO`.
- `Pedido(String id, String emailCliente, double monto)`:
  - Inicia en estado `PENDIENTE`.
  - `confirmar()` y `cancelar()` validan que el pedido esté `PENDIENTE` (si no, `IllegalStateException`).
- `ProcesadorPedidos(Notificador notificador)`:
  - `confirmar(Pedido pedido)`: confirma el pedido y envía una notificación a `pedido.emailCliente()` con el texto `"Pedido " + pedido.id() + " confirmado por $" + pedido.monto()`.
  - `cancelar(Pedido pedido, String motivo)`: cancela el pedido y envía una notificación con `"Pedido " + pedido.id() + " cancelado: " + motivo`.
