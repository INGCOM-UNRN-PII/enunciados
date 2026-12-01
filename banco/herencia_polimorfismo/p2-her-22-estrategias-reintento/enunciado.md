# Estrategias Polimórficas de Reintento

Implementá `EstrategiaReintento`, tres estrategias de backoff y `EjecutorConReintentos` en `ar.unrn` (sin usar `Thread.sleep`, registrando las esperas simuladas para tests determinísticos).

## Requisitos
- Interfaz `EstrategiaReintento`:
  - `boolean debeReintentar(int intentoFallido);` (`intentoFallido >= 1`).
  - `long esperaMilisegundos(int intentoFallido);` (`intentoFallido >= 1`).
- Implementaciones:
  - `ReintentoFijo(int maxReintentos, long esperaMs)`: `maxReintentos >= 0`, `esperaMs >= 0`. `debeReintentar` es `intentoFallido <= maxReintentos`; espera siempre `esperaMs`.
  - `ReintentoLineal(int maxReintentos, long pasoMs)`: `esperaMs = pasoMs * intentoFallido`.
  - `ReintentoExponencial(int maxReintentos, long baseMs, long topeMs)`: `baseMs > 0`, `topeMs >= baseMs`. `esperaMs = Math.min(topeMs, baseMs * (1L << (intentoFallido - 1)))`.
- `EjecutorConReintentos(EstrategiaReintento estrategia)`:
  - `<T> T ejecutar(Supplier<T> operacion)`: ejecuta la operación; si lanza `RuntimeException`, consulta `debeReintentar(intento)`. Si es `true`, acumula `esperaMilisegundos(intento)` en `esperaTotalSimuladaMs()` y reintenta; si es `false`, relanza la última excepción.
  - `int intentosRealizados()` y `long esperaTotalSimuladaMs()` de la última ejecución.
