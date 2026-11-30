# SRP — Separación de cálculo, formato y persistencia en facturación

Tenés que diseñar un módulo de facturación respetando el **Principio de Responsabilidad Única (SRP)**. En lugar de concentrar en la clase `Factura` el cálculo de impuestos, el formateo a texto y el almacenamiento, cada responsabilidad debe quedar en un componente separado en el paquete `ar.unrn`.

## Clases e interfaces requeridas

1. `ItemFactura` (clase):
   - Constructor `ItemFactura(String descripcion, int cantidad, double precioUnitario)`.
   - Validaciones: `descripcion` no puede ser nula ni estar en blanco (`IllegalArgumentException`); `cantidad` debe ser `> 0`; `precioUnitario` debe ser `>= 0`.
   - Métodos: `descripcion()`, `cantidad()`, `precioUnitario()`, `subtotal()` (`cantidad * precioUnitario`).

2. `Factura` (clase):
   - Constructor `Factura(String numero, String cliente, List<ItemFactura> items)`.
   - Validaciones: `numero` y `cliente` no nulos ni en blanco; `items` no nulo ni vacío (defensiva: copiar la lista).
   - Métodos: `numero()`, `cliente()`, `items()` (lista inmutable), `subtotalSinImpuestos()`.

3. `CalculadoraImpuestos` (clase):
   - Constructor `CalculadoraImpuestos(double alicuotaIva)` (ej. `0.21`). Debe validar que `alicuotaIva >= 0` y `<= 1.0`.
   - `double calcularIva(Factura factura)` (lanza `IllegalArgumentException` si `factura == null`).
   - `double calcularTotal(Factura factura)`: `subtotalSinImpuestos + iva`.

4. `FormateadorFactura` (clase):
   - `String formatearTexto(Factura factura, CalculadoraImpuestos calculadora)`: devuelve un resumen legible con número, cliente, subtotal, IVA y total con 2 decimales (usando `Locale.US` para punto decimal), por ejemplo:
     `Factura <numero> | Cliente: <cliente> | Subtotal: <sub:.2f> | IVA: <iva:.2f> | Total: <tot:.2f>`.

5. `RepositorioFacturas` (interfaz) y `RepositorioFacturasMemoria` (implementación):
   - `void guardar(Factura factura)` (si `factura == null`, `IllegalArgumentException`; si ya existe el mismo número, `IllegalStateException`).
   - `Optional<Factura> buscarPorNumero(String numero)`.
   - `List<Factura> listarTodas()`.
