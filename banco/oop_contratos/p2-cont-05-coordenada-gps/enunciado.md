# Objeto Valor `Coordenada`

Implementá `Coordenada` en `ar.unrn` con invariantes geográficos.

## Contrato
- `Coordenada(double latitud, double longitud)`:
  - `latitud` en `[-90.0, 90.0]`, `longitud` en `[-180.0, 180.0]` (si no o es `NaN`, `IllegalArgumentException`).
- `double latitud()`, `double longitud()`.
- `double distanciaKmHasta(Coordenada destino)`: usando fórmula de Haversine con radio terrestre `6371.0` km.
- `equals` y `hashCode` por valor exacto de latitud y longitud.
