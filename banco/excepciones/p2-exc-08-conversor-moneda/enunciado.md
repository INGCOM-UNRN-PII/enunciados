# Conversor de monedas con validación de tasas

Implementá en el paquete `ar.unrn`:

1. `MonedaNoSoportadaException` (checked) y `TasaInvalidaException` (unchecked).
2. `ConversorMoneda` (expresa tasas respecto a una moneda base, ej. `1 unidad = tasaEnBase`):
   - `public void registrarTasa(String codigo, double tasaRespectoBase)` (código no nulo/blanco en mayúsculas; `tasaRespectoBase <= 0` o `NaN`/`Infinite` lanza `TasaInvalidaException`).
   - `public double convertir(double monto, String origen, String destino) throws MonedaNoSoportadaException` (`monto < 0` lanza `IllegalArgumentException`; si `origen` o `destino` no están registrados, lanza `MonedaNoSoportadaException`; retorna `monto * tasa(origen) / tasa(destino)`).

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class ConversorMoneda {
    + registrarTasa(String, double) : void
    + convertir(double, String, String) : double
  }
  class MonedaNoSoportadaException <<exception>>
  class TasaInvalidaException <<exception>>
}
class Exception #f4f4f4
class RuntimeException #f4f4f4
Exception <|-- MonedaNoSoportadaException
RuntimeException <|-- TasaInvalidaException
```
