# Billetera Virtual con Límite Diario

Implementá `RelojFecha` (`LocalDate hoy();`) y `BilleteraVirtual` en `ar.unrn`.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  interface RelojFecha {
    + hoy() : LocalDate
  }
  class BilleteraVirtual {
    + <<create>> BilleteraVirtual(long, RelojFecha)
    + acreditar(long) : void
    + pagar(long) : void
    + saldoCentavos() : long
    + cupoDisponibleHoy() : long
  }
}
BilleteraVirtual ..> RelojFecha
```

## Contrato
- `BilleteraVirtual(long limiteDiarioCentavos, RelojFecha reloj)`: `limiteDiarioCentavos > 0`, `reloj != null`.
- `void acreditar(long centavos)`: `centavos > 0`.
- `void pagar(long centavos)`:
  - `centavos > 0`.
  - Si `centavos > saldo`, lanzá `IllegalStateException` ("Saldo insuficiente").
  - Si lo gastado en la fecha `reloj.hoy()` + `centavos` supera `limiteDiarioCentavos`, lanzá `IllegalStateException` ("Límite diario superado").
  - Al cambiar de día (`reloj.hoy()`), el cupo diario se reinicia automáticamente.
- `long saldoCentavos()` y `long cupoDisponibleHoy()`.
