# Control de Stock de Depósito

Implementá `ControlStock` en `ar.unrn` que administra stock disponible y reservado por SKU.

## Operaciones
- `void ingresar(String sku, int cantidad)`: suma stock disponible (`cantidad > 0`).
- `void reservar(String sku, int cantidad)`: mueve `cantidad` de disponible a reservado. Si no alcanza el disponible, lanzá `IllegalStateException`.
- `void confirmarReserva(String sku, int cantidad)`: descuenta de reservado. Si no alcanza el reservado, lanzá `IllegalStateException`.
- `void liberarReserva(String sku, int cantidad)`: devuelve `cantidad` de reservado a disponible.
- `int disponible(String sku)` y `int reservado(String sku)`: devuelven 0 si el SKU no fue registrado.
