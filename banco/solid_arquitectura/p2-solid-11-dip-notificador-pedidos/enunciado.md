# DIP — Inversión de dependencias en confirmación de pedidos

Aplicá el **Principio de Inversión de Dependencias (DIP)** en `ar.unrn`: `ServicioPedidos` (alto nivel) no debe instanciar ni depender de un cliente SMTP concreto, sino de puertos (interfaces).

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
