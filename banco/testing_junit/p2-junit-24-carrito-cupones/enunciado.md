# Carrito de compras con cupones y suite @Nested

Implementá en el paquete `ar.unrn`:

1. `Cupon` (inmutable): `String codigo()`, `int porcentaje()`, `double montoMinimo()`, `LocalDate vencimiento()`.
   - Valida `codigo` no vacío, `porcentaje` en `[1, 100]`, `montoMinimo >= 0`, `vencimiento != null` (`IllegalArgumentException`).
2. `CarritoCompras`:
   - Constructor `public CarritoCompras(RelojFecha reloj)` (`RelojFecha`: `LocalDate hoy()`).
   - `public void agregarItem(String nombre, double precioUnitario, int cantidad)`: valida `nombre` no vacío, `precioUnitario > 0`, `cantidad > 0`.
   - `public void aplicarCupon(Cupon cupon)`:
     - Si `cupon == null`, lanza `IllegalArgumentException`.
     - Si `reloj.hoy().isAfter(cupon.vencimiento())`, lanza `IllegalStateException` ("Cupón vencido").
     - Si `subtotal() < cupon.montoMinimo()`, lanza `IllegalStateException` ("Monto mínimo no alcanzado").
   - `public double subtotal()` y `public double total()`.
