# Medios de Pago Polimórficos

Implementá la interfaz `MedioPago` (`double calcularMontoFinal(double montoBase);`) en `ar.unrn` y tres implementaciones:
- `PagoEfectivo`: 10% de descuento.
- `PagoTarjetaCredito(int cuotas)`: 1 cuota sin recargo; 2 a 6 cuotas +15%; más de 6 cuotas lanzá `IllegalArgumentException`.
- `PagoTransferencia(double topeMaximo)`: sin recargo ni descuento, pero si `montoBase > topeMaximo` lanzá `IllegalStateException`.
- `CajaCobro`: `double cobrar(double montoBase, MedioPago medio)`.

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  interface MedioPago {
    + calcularMontoFinal(double) : double
  }
  class CajaCobro {
    + cobrar(double, MedioPago) : double
  }
  class PagoEfectivo {
    + calcularMontoFinal(double) : double
  }
  class PagoTarjetaCredito {
    + <<create>> PagoTarjetaCredito(int)
    + calcularMontoFinal(double) : double
  }
  class PagoTransferencia {
    + <<create>> PagoTransferencia(double)
    + calcularMontoFinal(double) : double
  }
}
MedioPago <|.. PagoEfectivo
MedioPago <|.. PagoTarjetaCredito
MedioPago <|.. PagoTransferencia
CajaCobro ..> MedioPago
```
