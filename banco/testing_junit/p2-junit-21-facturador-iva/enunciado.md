# Calculador de factura con IVA por categoría y medio de pago

Implementá en el paquete `ar.unrn`:

1. Enum `CategoriaProducto`: `ALIMENTOS` (IVA 10.5%), `ELECTRONICA` (IVA 21%), `LIBROS` (IVA 0%).
2. Enum `MedioPago`: `EFECTIVO` (-5% sobre total con IVA), `DEBITO` (0%), `CREDITO` (+10% sobre total con IVA).
3. `CalculadorFactura`:
   - `public double calcularTotal(double neto, CategoriaProducto categoria, MedioPago medioPago)`:
     - Si `neto <= 0` o algún enum es `null`, lanza `IllegalArgumentException`.
     - Primero aplica el IVA de la categoría al `neto`, y sobre ese monto aplica el ajuste del medio de pago.
