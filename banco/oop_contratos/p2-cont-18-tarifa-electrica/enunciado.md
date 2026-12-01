# Tarifa Eléctrica Escalonada

Implementá la clase inmutable `TarifaElectrica` en `ar.unrn` que modele un esquema de facturación por consumo en kWh.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class TarifaElectrica {
    + <<create>> TarifaElectrica(long, long, int, long)
    + calcularCostoCentavos(int) : long
    + cargoFijoCentavos() : long
    + precioKwhBaseCentavos() : long
    + umbralExcedenteKwh() : int
    + precioKwhExcedenteCentavos() : long
  }
}
```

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
