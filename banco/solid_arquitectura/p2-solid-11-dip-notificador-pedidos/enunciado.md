# DIP — Inversión de dependencias en confirmación de pedidos

Aplicá el **Principio de Inversión de Dependencias (DIP)** en `ar.unrn`: `ServicioPedidos` (alto nivel) no debe instanciar ni depender de un cliente SMTP concreto, sino de puertos (interfaces).

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  interface PuertoNotificacion {
    + notificar(String, String) : void
  }
  interface PuertoRepositorioOrdenes {
    + guardar(OrdenCompra) : void
    + buscar(String) : Optional<OrdenCompra>
  }
  class NotificadorEnMemoria {
    + notificar(String, String) : void
    + mensajesEnviados() : List<String>
  }
  class OrdenCompra <<record>>
  class RepositorioOrdenesMemoria {
    + guardar(OrdenCompra) : void
    + buscar(String) : Optional<OrdenCompra>
  }
  class ServicioPedidos {
    + <<create>> ServicioPedidos(PuertoRepositorioOrdenes, PuertoNotificacion)
    + confirmar(OrdenCompra) : void
  }
}
PuertoNotificacion <|.. NotificadorEnMemoria
PuertoRepositorioOrdenes <|.. RepositorioOrdenesMemoria
PuertoRepositorioOrdenes ..> OrdenCompra
RepositorioOrdenesMemoria ..> OrdenCompra
ServicioPedidos ..> OrdenCompra
ServicioPedidos ..> PuertoNotificacion
ServicioPedidos ..> PuertoRepositorioOrdenes
```

## Especificación

1. `OrdenCompra` (record): `(String id, String emailCliente, double monto)`.
2. `PuertoRepositorioOrdenes` (interfaz):
   - `void guardar(OrdenCompra orden)`
   - `Optional<OrdenCompra> buscar(String id)`
3. `PuertoNotificacion` (interfaz):
   - `void notificar(String destinatario, String mensaje)`
4. `RepositorioOrdenesMemoria` (implementa `PuertoRepositorioOrdenes`).
5. `NotificadorEnMemoria` (implementa `PuertoNotificacion`):
   - Guarda los mensajes enviados en una lista (`List<String> mensajesEnviados()`) con formato `"PARA:" + destinatario + "|" + mensaje`.
6. `ServicioPedidos` (clase):
   - Constructor `ServicioPedidos(PuertoRepositorioOrdenes repo, PuertoNotificacion notificador)`.
   - `void confirmar(OrdenCompra orden)`: valida `orden != null` y `monto > 0`, guarda la orden y notifica al `emailCliente` con el mensaje `"Orden " + id + " confirmada"`.
