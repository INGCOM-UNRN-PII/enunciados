# Motor de Reglas de Puntuación

Implementá `EventoJuego`, la interfaz `ReglaPuntuacion`, sus implementaciones y `MotorPuntuacion` en `ar.unrn`.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  interface ReglaPuntuacion {
    + calcularPuntos(EventoJuego) : int
  }
  class EventoJuego {
    + <<create>> EventoJuego(int, int, boolean)
    + puntosBase() : int
    + rachaActual() : int
    + esJefe() : boolean
  }
  class MotorPuntuacion {
    + <<create>> MotorPuntuacion(List<ReglaPuntuacion>)
    + evaluar(EventoJuego) : int
  }
  class ReglaBase {
    + calcularPuntos(EventoJuego) : int
  }
  class ReglaBonusJefe {
    + <<create>> ReglaBonusJefe(int)
    + calcularPuntos(EventoJuego) : int
  }
  class ReglaBonusRacha {
    + <<create>> ReglaBonusRacha(int)
    + calcularPuntos(EventoJuego) : int
  }
}
ReglaPuntuacion <|.. ReglaBase
ReglaPuntuacion <|.. ReglaBonusJefe
ReglaPuntuacion <|.. ReglaBonusRacha
MotorPuntuacion ..> EventoJuego
MotorPuntuacion ..> ReglaPuntuacion
ReglaBase ..> EventoJuego
ReglaBonusJefe ..> EventoJuego
ReglaBonusRacha ..> EventoJuego
ReglaPuntuacion ..> EventoJuego
```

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
