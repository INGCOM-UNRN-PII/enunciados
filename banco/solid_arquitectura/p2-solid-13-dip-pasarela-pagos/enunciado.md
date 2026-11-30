# DIP — Servicio de cobros desacoplado de pasarelas externas

Diseñá un módulo de checkout en `ar.unrn` que dependa de una abstracción `PasarelaPago` y permita testear éxitos, rechazos y reintentos con una pasarela simulada en memoria.

## Especificación

1. `ResultadoCobro` (record): `(boolean aprobado, String codigoTransaccion, String mensajeError)`.
2. `PasarelaPago` (interfaz):
   - `ResultadoCobro cobrar(String tarjeta, double monto)`
3. `PasarelaSimulada` (implementa `PasarelaPago`):
   - Constructor `PasarelaSimulada(double limiteMaximo)` (si `monto <= limiteMaximo` aprueba con código `"TX-" + secuencia`, si no rechaza con `aprobado=false`, `codigoTransaccion=null`, `mensajeError="Fondos insuficientes"`).
4. `RegistroCobros` (interfaz):
   - `void registrar(String ordenId, ResultadoCobro resultado)`
5. `ServicioCheckout` (clase):
   - Constructor `ServicioCheckout(PasarelaPago pasarela, RegistroCobros registro)`.
   - `ResultadoCobro procesarPago(String ordenId, String tarjeta, double monto)`:
     - Valida `ordenId` no blanco, `tarjeta` no blanco, `monto > 0`.
     - Invoca `pasarela.cobrar(tarjeta, monto)` y siempre registra el resultado en `registro`.
     - Devuelve el `ResultadoCobro`.
