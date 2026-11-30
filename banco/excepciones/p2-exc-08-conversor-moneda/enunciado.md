# Conversor de monedas con validación de tasas

Implementá en el paquete `ar.unrn`:

1. `MonedaNoSoportadaException` (checked) y `TasaInvalidaException` (unchecked).
2. `ConversorMoneda` (expresa tasas respecto a una moneda base, ej. `1 unidad = tasaEnBase`):
   - `public void registrarTasa(String codigo, double tasaRespectoBase)` (código no nulo/blanco en mayúsculas; `tasaRespectoBase <= 0` o `NaN`/`Infinite` lanza `TasaInvalidaException`).
   - `public double convertir(double monto, String origen, String destino) throws MonedaNoSoportadaException` (`monto < 0` lanza `IllegalArgumentException`; si `origen` o `destino` no están registrados, lanza `MonedaNoSoportadaException`; retorna `monto * tasa(origen) / tasa(destino)`).
