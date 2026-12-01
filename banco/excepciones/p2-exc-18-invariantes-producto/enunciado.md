# Validación de invariantes en entidad facturable

Implementá `ProductoFacturable` en el paquete `ar.unrn` manteniendo sus invariantes en todo momento:

- Invariantes:
  - `codigo`: no nulo y no en blanco (`!codigo.isBlank()`).
  - `precioBase`: estrictamente mayor a `0`.
  - `descuentoPorcentaje`: entre `0` y `100` inclusive.
  - `stock`: mayor o igual a `0`.
- Constructor `public ProductoFacturable(String codigo, double precioBase, int descuentoPorcentaje, int stock)`: si alguna invariante no se cumple, lanzá `IllegalArgumentException`.
- Métodos mutadores:
  - `public void cambiarPrecio(double nuevoPrecio)`: si `<= 0`, lanza `IllegalArgumentException` sin modificar el precio actual.
  - `public void aplicarDescuento(int porcentaje)`: si `< 0 || > 100`, lanza `IllegalArgumentException` sin modificar el descuento actual.
  - `public void descontarStock(int cantidad)`: si `cantidad <= 0`, lanza `IllegalArgumentException`; si `cantidad > stock`, lanza `IllegalStateException` sin modificar el stock.
- Consultas:
  - `public double precioFinal()`: `precioBase * (1 - descuentoPorcentaje / 100.0)`.
  - Getters: `codigo()`, `precioBase()`, `descuentoPorcentaje()`, `stock()`.
