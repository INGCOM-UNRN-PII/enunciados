# Calculadora de Tarifas de Envío

Implementá en `ar.unrn` el enum `ModalidadEnvio` (`ESTANDAR`, `EXPRESS`) y las clases `DesgloseTarifa` y `CalculadoraTarifas`.

## Reglas de negocio
- Precondiciones en `calcular(double pesoKg, int distanciaKm, ModalidadEnvio modalidad)`:
  - `pesoKg > 0` y `pesoKg <= 50.0`, si no lanzá `IllegalArgumentException`.
  - `distanciaKm > 0`, si no lanzá `IllegalArgumentException`.
  - `modalidad != null`, si no lanzá `IllegalArgumentException`.
- Costo base: `$1500.0`.
- Costo por peso: `pesoKg * 200.0`.
- Costo por distancia: `distanciaKm * 15.0`.
- Si `modalidad == EXPRESS`, se aplica un recargo del 50% sobre `(costoBase + costoPeso + costoDistancia)`.
- `DesgloseTarifa` expone `costoBase()`, `costoPeso()`, `costoDistancia()`, `recargoExpress()` y `total()`.
