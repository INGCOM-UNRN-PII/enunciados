# Motor de Descuentos de Carrito

Implementá `MotorDescuentos` en `ar.unrn` y probalo usando fixtures `@BeforeEach`.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class MotorDescuentos {
    + calcularTotalConDescuento(double, String) : double
  }
}
```

## Reglas
- `calcularTotalConDescuento(double subtotal, String codigoCupon)`:
  - `subtotal` debe ser `>= 0` (si no, `IllegalArgumentException`).
  - Descuento por volumen:
    - Si `subtotal >= 50000`, 15% de descuento.
    - Si `subtotal >= 20000` y `< 50000`, 10% de descuento.
    - Si `< 20000`, 0%.
  - Cupón adicional (se aplica sobre el monto ya descontado por volumen):
    - `"BIENVENIDA10"`: 10% adicional, pero el descuento total acumulado (volumen + cupón) no puede superar `$15000.0`.
    - `null` o vacío: sin cupón adicional.
    - Cualquier otro código: lanzá `IllegalArgumentException`.
  - Redondeá el resultado final a 2 decimales (`Math.round(val * 100.0) / 100.0`).
