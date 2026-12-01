# Tarifa Eléctrica Escalonada

Implementá la clase inmutable `TarifaElectrica` en `ar.unrn` que modele un esquema de facturación por consumo en kWh.

## Contratos e invariantes
- Constructor `TarifaElectrica(long cargoFijoCentavos, long precioKwhBaseCentavos, int umbralExcedenteKwh, long precioKwhExcedenteCentavos)`:
  - `cargoFijoCentavos >= 0`.
  - `precioKwhBaseCentavos > 0`.
  - `umbralExcedenteKwh > 0`.
  - `precioKwhExcedenteCentavos >= precioKwhBaseCentavos`.
  - Si alguna no se cumple, lanzá `IllegalArgumentException`.
- `long calcularCostoCentavos(int consumoKwh)`:
  - `consumoKwh >= 0` (`IllegalArgumentException`).
  - Hasta `umbralExcedenteKwh` inclusive paga `precioKwhBaseCentavos`; cada kWh por encima del umbral paga `precioKwhExcedenteCentavos`, más `cargoFijoCentavos`.
- Implementá `equals` y `hashCode`.
