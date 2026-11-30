# Reglas de Descuento Polimórficas

Implementá la interfaz `ReglaDescuento` (`double aplicar(double precio);`) en `ar.unrn`:
- `DescuentoPorcentaje(double porcentaje)`: `0 <= porcentaje <= 100`.
- `DescuentoMontoFijo(double monto)`: `monto >= 0`; el resultado nunca es menor a `0.0`.
- `DescuentoCompuesto(List<ReglaDescuento> reglas)`: aplica las reglas en orden secuencial sobre el precio resultante de la anterior.
