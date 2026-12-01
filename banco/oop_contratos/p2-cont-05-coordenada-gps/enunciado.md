# Objeto Valor `Coordenada`

Implementá `Coordenada` en `ar.unrn` con invariantes geográficos.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class Coordenada {
    + <<create>> Coordenada(double, double)
    + latitud() : double
    + longitud() : double
    + distanciaKmHasta(Coordenada) : double
  }
}
```

## Contrato
- `Coordenada(double latitud, double longitud)`:
  - `latitud` en `[-90.0, 90.0]`, `longitud` en `[-180.0, 180.0]` (si no o es `NaN`, `IllegalArgumentException`).
- `double latitud()`, `double longitud()`.
- `double distanciaKmHasta(Coordenada destino)`: usando fórmula de Haversine con radio terrestre `6371.0` km.
- `equals` y `hashCode` por valor exacto de latitud y longitud.
