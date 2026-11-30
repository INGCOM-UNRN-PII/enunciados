# Medios de Pago Polimórficos

Implementá la interfaz `MedioPago` (`double calcularMontoFinal(double montoBase);`) en `ar.unrn` y tres implementaciones:
- `PagoEfectivo`: 10% de descuento.
- `PagoTarjetaCredito(int cuotas)`: 1 cuota sin recargo; 2 a 6 cuotas +15%; más de 6 cuotas lanzá `IllegalArgumentException`.
- `PagoTransferencia(double topeMaximo)`: sin recargo ni descuento, pero si `montoBase > topeMaximo` lanzá `IllegalStateException`.
- `CajaCobro`: `double cobrar(double montoBase, MedioPago medio)`.
