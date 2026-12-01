# LSP — Cuentas bancarias con contratos consistentes de extracción

Modelá cuentas bancarias en `ar.unrn` respetando **LSP** (ninguna subclase puede lanzar `UnsupportedOperationException` en un método heredado ni debilitar/romper el contrato de `extraer`).

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  interface CuentaConsultable {
    + titular() : String
    + saldo() : double
  }
  interface CuentaOperable {
    + depositar(double) : void
    + extraer(double) : boolean
  }
  class CajaAhorro {
    + <<create>> CajaAhorro(String, double)
    + titular() : String
    + saldo() : double
    + depositar(double) : void
    + extraer(double) : boolean
  }
  class CuentaCorriente {
    + <<create>> CuentaCorriente(String, double, double)
    + titular() : String
    + saldo() : double
    + depositar(double) : void
    + extraer(double) : boolean
  }
  class CuentaPlazoFijo {
    + <<create>> CuentaPlazoFijo(String, double, double)
    + titular() : String
    + saldo() : double
    + calcularInteres(int) : double
  }
  class ProcesadorTransferencias {
    + transferir(CuentaOperable, CuentaOperable, double) : boolean
  }
}
CuentaConsultable <|-- CuentaOperable
CuentaConsultable <|.. CuentaPlazoFijo
CuentaOperable <|.. CajaAhorro
CuentaOperable <|.. CuentaCorriente
ProcesadorTransferencias ..> CuentaOperable
```

## Especificación

1. `CuentaConsultable` (interfaz):
   - `String titular()`
   - `double saldo()`

2. `CuentaOperable` (interfaz que extiende `CuentaConsultable`):
   - `void depositar(double monto)` (`monto > 0`, si no `IllegalArgumentException`)
   - `boolean extraer(double monto)`: intenta extraer `monto > 0`. Devuelve `true` si pudo extraer, `false` si no hay fondos suficientes (sin lanzar excepción por falta de fondos).

3. `CajaAhorro` (implementa `CuentaOperable`):
   - `CajaAhorro(String titular, double saldoInicial)` (`saldoInicial >= 0`).
   - Permite extraer mientras `saldo >= monto`.

4. `CuentaCorriente` (implementa `CuentaOperable`):
   - `CuentaCorriente(String titular, double saldoInicial, double limiteDescubierto)` (`limiteDescubierto >= 0`).
   - Permite extraer mientras `saldo + limiteDescubierto >= monto`.

5. `CuentaPlazoFijo` (implementa solo `CuentaConsultable`, NO `CuentaOperable`):
   - `CuentaPlazoFijo(String titular, double capital, double tasaAnual)` (`capital > 0`, `tasaAnual >= 0`).
   - `double calcularInteres(int dias)` (`capital * tasaAnual * dias / 365.0`).

6. `ProcesadorTransferencias` (clase):
   - `boolean transferir(CuentaOperable origen, CuentaOperable destino, double monto)`: si `origen.extraer(monto)` es `true`, deposita en `destino` y devuelve `true`; si no, devuelve `false`.
