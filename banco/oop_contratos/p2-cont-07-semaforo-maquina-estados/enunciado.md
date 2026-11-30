# Semáforo bajo *Tell, Don't Ask*

Implementá `EstadoSemaforo` (`ROJO`, `AMARILLO`, `VERDE`, `INTERMITENTE`) y `Semaforo` en `ar.unrn`.

## Contrato
- Inicia en `ROJO`.
- `void avanzar()`:
  - Ciclo normal: `ROJO -> VERDE -> AMARILLO -> ROJO`.
  - Si está en `INTERMITENTE`, lanzá `IllegalStateException`.
- `void ponerIntermitente()`: pasa a `INTERMITENTE` (si ya está en `INTERMITENTE`, lanzá `IllegalStateException`).
- `void restaurar()`: vuelve a `ROJO` desde `INTERMITENTE` (si no está en `INTERMITENTE`, lanzá `IllegalStateException`).
- `boolean puedeCircular()`: `true` solo en `VERDE`.
- `EstadoSemaforo estadoActual()`.
