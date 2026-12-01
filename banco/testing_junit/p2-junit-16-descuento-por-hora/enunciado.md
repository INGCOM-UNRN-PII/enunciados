# Calculadora de precio horario con Reloj inyectado y tests parametrizados

Implementá en el paquete `ar.unrn`:

1. `Reloj` (interfaz ya provista): `LocalTime horaActual();`.
2. `CalculadoraPrecioHorario`:
   - Constructor `public CalculadoraPrecioHorario(Reloj reloj)` (`reloj == null` -> `IllegalArgumentException`).
   - `public double calcular(double precioBase)`:
     - Si `precioBase <= 0`, lanza `IllegalArgumentException`.
     - En horario de happy hour (`18:00` inclusive a `20:00` exclusivo, es decir `18 <= hora < 20`), aplica `25%` de descuento (`precioBase * 0.75`).
     - En horario nocturno (`22:00` inclusive a `06:00` exclusivo), aplica `10%` de recargo (`precioBase * 1.10`).
     - En el resto del día, devuelve `precioBase`.
   - Testéalo con `@ParameterizedTest` (`@CsvSource`) cubriendo los bordes exactos (`05:59`, `06:00`, `17:59`, `18:00`, `19:59`, `20:00`, `21:59`, `22:00`).

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  interface Reloj {
    + horaActual() : LocalTime
  }
  class CalculadoraPrecioHorario {
    + <<create>> CalculadoraPrecioHorario(Reloj)
    + calcular(double) : double
  }
}
CalculadoraPrecioHorario ..> Reloj
```
