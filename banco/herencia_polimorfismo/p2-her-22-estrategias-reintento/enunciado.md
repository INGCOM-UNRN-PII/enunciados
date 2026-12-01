# Estrategias Polimórficas de Reintento

Implementá `EstrategiaReintento`, tres estrategias de backoff y `EjecutorConReintentos` en `ar.unrn` (sin usar `Thread.sleep`, registrando las esperas simuladas para tests determinísticos).

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  interface EstrategiaReintento {
    + debeReintentar(int) : boolean
    + esperaMilisegundos(int) : long
  }
  class EjecutorConReintentos {
    + <<create>> EjecutorConReintentos(EstrategiaReintento)
    + <T> ejecutar(Supplier<T>) : T
    + intentosRealizados() : int
    + esperaTotalSimuladaMs() : long
  }
  class ReintentoExponencial {
    + <<create>> ReintentoExponencial(int, long, long)
    + debeReintentar(int) : boolean
    + esperaMilisegundos(int) : long
  }
  class ReintentoFijo {
    + <<create>> ReintentoFijo(int, long)
    + debeReintentar(int) : boolean
    + esperaMilisegundos(int) : long
  }
  class ReintentoLineal {
    + <<create>> ReintentoLineal(int, long)
    + debeReintentar(int) : boolean
    + esperaMilisegundos(int) : long
  }
}
EstrategiaReintento <|.. ReintentoExponencial
EstrategiaReintento <|.. ReintentoFijo
EstrategiaReintento <|.. ReintentoLineal
EjecutorConReintentos ..> EstrategiaReintento
```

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
