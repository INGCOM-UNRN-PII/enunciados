# OCP — Pipeline de reglas de validación de pedidos

Construí un validador de pedidos extensible en `ar.unrn` donde cada regla de negocio se implementa por separado.

## Especificación

1. `Pedido` (record): `(String id, double monto, int cantidadItems, boolean clienteActivo)`.
2. `ResultadoValidacion` (clase):
   - `boolean esValido()` (true si la lista de errores está vacía).
   - `List<String> errores()` (inmutable).
3. `ReglaPedido` (interfaz):
   - `Optional<String> validar(Pedido pedido)` (devuelve `Optional.empty()` si cumple la regla, o un mensaje de error si falla).
4. Reglas concretas:
   - `ReglaClienteActivo`: falla con `"El cliente no está activo"` si `!pedido.clienteActivo()`.
   - `ReglaCantidadMinima(int minimo)`: falla con `"Cantidad insuficiente"` si `pedido.cantidadItems() < minimo`.
   - `ReglaMontoMaximo(double maximo)`: falla con `"Monto excede el límite"` si `pedido.monto() > maximo`.
5. `ValidadorPedido` (clase):
   - Constructor `ValidadorPedido(List<ReglaPedido> reglas)`.
   - `ResultadoValidacion validar(Pedido pedido)`: evalúa **todas** las reglas y acumula todos los errores encontrados.
