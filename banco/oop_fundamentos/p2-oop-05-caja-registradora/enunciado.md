# Caja Registradora

Implementá la clase `CajaRegistradora` en `ar.unrn` que controle apertura, ventas, devoluciones y cierre de caja.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class CajaRegistradora {
    + <<create>> CajaRegistradora()
    + abrir(double) : void
    + registrarVenta(double) : void
    + registrarDevolucion(double) : void
    + cerrar() : double
    + estaAbierta() : boolean
    + saldoActual() : double
    + cantidadOperaciones() : int
  }
}
```

## Requisitos
- Inicia cerrada con saldo `0.0`.
- `void abrir(double fondoInicial)`: `fondoInicial >= 0` (`IllegalArgumentException`). Si ya está abierta, lanzá `IllegalStateException`.
- `void registrarVenta(double monto)`: requiere caja abierta (`IllegalStateException`) y `monto > 0` (`IllegalArgumentException`).
- `void registrarDevolucion(double monto)`: requiere caja abierta (`IllegalStateException`), `monto > 0` (`IllegalArgumentException`), y `monto <= saldoActual()` (si no, `IllegalStateException`).
- `double cerrar()`: requiere caja abierta (`IllegalStateException`). Cierra la caja y retorna el saldo final (dejando la caja lista para una nueva apertura, con `saldoActual() == 0`).
- `boolean estaAbierta()`, `double saldoActual()`, `int cantidadOperaciones()`.
