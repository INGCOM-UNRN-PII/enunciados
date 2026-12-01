# Objeto Valor Inmutable `Duracion`

Implementá la clase inmutable `Duracion` en `ar.unrn` que represente duraciones no negativas con precisión de segundos e implemente `Comparable<Duracion>`.

## Contratos e invariantes
- Fábricas:
  - `Duracion.deSegundos(long segundos)`: `segundos >= 0` (`IllegalArgumentException`).
  - `Duracion.deMinutos(long minutos)`: `minutos >= 0` (`IllegalArgumentException`).
  - `Duracion.deHMS(int horas, int minutos, int segundos)`: todos `>= 0` (`IllegalArgumentException`).
- `long totalSegundos()`.
- `Duracion sumar(Duracion otra)`: `otra != null` (`IllegalArgumentException`).
- `Duracion restar(Duracion otra)`: `otra != null` (`IllegalArgumentException`); si `otra.totalSegundos() > this.totalSegundos()`, lanzá `IllegalArgumentException`.
- `Duracion escalar(int factor)`: `factor >= 0` (`IllegalArgumentException`).
- `String formatear()`: retorna `"HH:MM:SS"` (horas puede superar 24, con mínimo 2 dígitos).
- Implementá `compareTo`, `equals` y `hashCode`.
