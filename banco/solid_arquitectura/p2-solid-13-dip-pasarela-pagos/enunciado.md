# DIP — Servicio de cobros desacoplado de pasarelas externas

Diseñá un módulo de checkout en `ar.unrn` que dependa de una abstracción `PasarelaPago` y permita testear éxitos, rechazos y reintentos con una pasarela simulada en memoria.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  interface PasarelaPago {
    + cobrar(String, double) : ResultadoCobro
  }
  interface RegistroCobros {
    + registrar(String, ResultadoCobro) : void
  }
  class PasarelaSimulada {
    + <<create>> PasarelaSimulada(double)
    + cobrar(String, double) : ResultadoCobro
  }
  class ResultadoCobro <<record>>
  class ServicioCheckout {
    + <<create>> ServicioCheckout(PasarelaPago, RegistroCobros)
    + procesarPago(String, String, double) : ResultadoCobro
  }
}
PasarelaPago <|.. PasarelaSimulada
PasarelaPago ..> ResultadoCobro
PasarelaSimulada ..> ResultadoCobro
RegistroCobros ..> ResultadoCobro
ServicioCheckout ..> PasarelaPago
ServicioCheckout ..> RegistroCobros
ServicioCheckout ..> ResultadoCobro
```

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
