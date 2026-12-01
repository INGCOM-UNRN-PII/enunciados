# SRP — Emisión de factura electrónica por responsabilidades

Implementá en el paquete `ar.unrn` un módulo de facturación electrónica que separe el cálculo impositivo, la autorización fiscal (CAE) y el formateo del comprobante.

## Especificación

1. `ItemFactura` (record): `(String descripcion, int cantidad, double precioUnitario, double alicuotaIva)`.
   - Validar en constructor compacto: `descripcion` no nula ni en blanco, `cantidad > 0`, `precioUnitario >= 0`, `alicuotaIva >= 0 && alicuotaIva <= 1.0`. Caso contrario lanzar `IllegalArgumentException`.
2. `TotalesFactura` (record): `(double subtotalNeto, double totalIva, double totalFinal)`.
3. `CalculadoraFactura`:
   - `TotalesFactura calcular(List<ItemFactura> items)`: si la lista es nula o vacía lanza `IllegalArgumentException`. Calcula la suma de `cantidad * precioUnitario` como neto, la suma de `netoItem * alicuotaIva` como IVA y la suma de ambos como total final.
4. `AutorizadorFiscal` (interfaz):
   - `String solicitarCae(String cuitCliente, double totalFinal)`
5. `AutorizadorFiscalSimulado` (implementa `AutorizadorFiscal`):
   - Constructor `AutorizadorFiscalSimulado(String prefijo)`.
   - Valida `cuitCliente` no nulo ni en blanco y `totalFinal > 0`. Devuelve `prefijo + "-" + secuencia` (comenzando en 1).
6. `FormateadorFactura`:
   - `String formatear(String cuitCliente, TotalesFactura totales, String cae)`: devuelve `"CUIT:" + cuitCliente + "|TOTAL:" + String.format(Locale.US, "%.2f", totales.totalFinal()) + "|CAE:" + cae`.
7. `FacturaEmitida` (record): `(String cuitCliente, TotalesFactura totales, String cae, String comprobante)`.
8. `ServicioFacturacion`:
   - Constructor `ServicioFacturacion(CalculadoraFactura calculadora, AutorizadorFiscal autorizador, FormateadorFactura formateador)`.
   - `FacturaEmitida emitir(String cuitCliente, List<ItemFactura> items)`: valida `cuitCliente` no nulo ni en blanco, calcula totales, solicita CAE y formatea el comprobante.
