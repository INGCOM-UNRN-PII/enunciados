# Semáforo bajo *Tell, Don't Ask*

Implementá `EstadoSemaforo` (`ROJO`, `AMARILLO`, `VERDE`, `INTERMITENTE`) y `Semaforo` en `ar.unrn`.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  enum EstadoSemaforo {
    ROJO
    AMARILLO
    VERDE
    INTERMITENTE
  }
  class Semaforo {
    + avanzar() : void
    + ponerIntermitente() : void
    + restaurar() : void
    + puedeCircular() : boolean
    + estadoActual() : EstadoSemaforo
  }
}
Semaforo ..> EstadoSemaforo
```

## Contrato
- Inicia en `ROJO`.
- `void avanzar()`:
  - Ciclo normal: `ROJO -> VERDE -> AMARILLO -> ROJO`.
  - Si está en `INTERMITENTE`, lanzá `IllegalStateException`.
- `void ponerIntermitente()`: pasa a `INTERMITENTE` (si ya está en `INTERMITENTE`, lanzá `IllegalStateException`).
- `void restaurar()`: vuelve a `ROJO` desde `INTERMITENTE` (si no está en `INTERMITENTE`, lanzá `IllegalStateException`).
- `boolean puedeCircular()`: `true` solo en `VERDE`.
- `EstadoSemaforo estadoActual()`.
