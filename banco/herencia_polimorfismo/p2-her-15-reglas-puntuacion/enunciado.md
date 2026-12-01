# Motor de Reglas de Puntuación

Implementá `EventoJuego`, la interfaz `ReglaPuntuacion`, sus implementaciones y `MotorPuntuacion` en `ar.unrn`.

## Requisitos
- `EventoJuego(int puntosBase, int rachaActual, boolean esJefe)`:
  - `puntosBase >= 0`, `rachaActual >= 0` (`IllegalArgumentException`).
- Interfaz `ReglaPuntuacion`:
  - `int calcularPuntos(EventoJuego evento);`
- Implementaciones:
  - `ReglaBase`: retorna `evento.puntosBase()`.
  - `ReglaBonusRacha(int puntosPorRacha)`: `puntosPorRacha >= 0` (`IllegalArgumentException`). Retorna `evento.rachaActual() * puntosPorRacha`.
  - `ReglaBonusJefe(int multiplicador)`: `multiplicador >= 1` (`IllegalArgumentException`). Si `evento.esJefe()` es `true`, retorna `evento.puntosBase() * (multiplicador - 1)` como bonus adicional; si no, retorna `0`.
- `MotorPuntuacion(List<ReglaPuntuacion> reglas)`:
  - `reglas != null`, sin elementos nulos.
  - `int evaluar(EventoJuego evento)`: `evento != null` (`IllegalArgumentException`). Suma el resultado de todas las reglas.
