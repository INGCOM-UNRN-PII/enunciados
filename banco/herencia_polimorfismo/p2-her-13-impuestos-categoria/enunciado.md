# Impuestos Polimórficos por Categoría Fiscal

Implementá la interfaz `CategoriaFiscal`, sus implementaciones y `CalculadoraFiscal` en `ar.unrn`.

## Requisitos
- Interfaz `CategoriaFiscal`:
  - `long calcularImpuestoCentavos(long precioBaseCentavos);`
- Implementaciones:
  - `CategoriaExenta`: `0%`.
  - `CategoriaCanastaBasica`: `10%` del precio base.
  - `CategoriaGeneral`: `21%` del precio base.
  - `CategoriaLujo`: `35%` del precio base más un adicional fijo de `500` centavos (si `precioBaseCentavos > 0`, si es `0` retorna `0`).
  - Todas validan `precioBaseCentavos >= 0` (`IllegalArgumentException`).
- `ProductoFiscal(String nombre, long precioBaseCentavos, CategoriaFiscal categoria)`:
  - `nombre` no nulo ni en blanco, `precioBaseCentavos >= 0`, `categoria != null` (`IllegalArgumentException`).
  - `long precioFinalCentavos()`: `precioBaseCentavos + categoria.calcularImpuestoCentavos(precioBaseCentavos)`.
- `CalculadoraFiscal`:
  - `static long totalImpuestos(List<ProductoFiscal> productos)`: suma los impuestos de todos los productos (`productos != null`, sin elementos nulos).
