# SRP — Emisión de factura electrónica por responsabilidades

Implementá en el paquete `ar.unrn` un módulo de facturación electrónica que separe el cálculo impositivo, la autorización fiscal (CAE) y el formateo del comprobante.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  interface AutorizadorFiscal {
    + solicitarCae(String, double) : String
  }
  class AutorizadorFiscalSimulado {
    + <<create>> AutorizadorFiscalSimulado(String)
    + solicitarCae(String, double) : String
  }
  class CalculadoraFactura {
    + calcular(List<ItemFactura>) : TotalesFactura
  }
  class FacturaEmitida <<record>>
  class FormateadorFactura {
    + formatear(String, TotalesFactura, String) : String
  }
  class ItemFactura <<record>>
  class ServicioFacturacion {
    + <<create>> ServicioFacturacion(CalculadoraFactura, AutorizadorFiscal, FormateadorFactura)
    + emitir(String, List<ItemFactura>) : FacturaEmitida
  }
  class TotalesFactura <<record>>
}
AutorizadorFiscal <|.. AutorizadorFiscalSimulado
CalculadoraFactura ..> ItemFactura
CalculadoraFactura ..> TotalesFactura
FormateadorFactura ..> TotalesFactura
ServicioFacturacion ..> AutorizadorFiscal
ServicioFacturacion ..> CalculadoraFactura
ServicioFacturacion ..> FacturaEmitida
ServicioFacturacion ..> FormateadorFactura
ServicioFacturacion ..> ItemFactura
```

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
