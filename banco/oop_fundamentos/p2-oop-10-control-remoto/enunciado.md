# Control Remoto de Televisor

Implementá la clase `ControlRemoto` en `ar.unrn` que controle encendido, canal (`1..999`), volumen (`0..100`) y mute.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class ControlRemoto {
    + toggleEncendido() : void
    + subirCanal() : void
    + bajarCanal() : void
    + irACanal(int) : void
    + subirVolumen() : void
    + bajarVolumen() : void
    + toggleMute() : void
    + volumenEfectivo() : int
    + estaEncendido() : boolean
    + estaMuteado() : boolean
    .. y 2 métodos más ..
  }
}
```

## Requisitos
- Inicia apagado, canal `1`, volumen `20`, sin mute.
- `void toggleEncendido()`.
- `void subirCanal()`, `void bajarCanal()`: solo actúan si está encendido (si está apagado, lanzá `IllegalStateException`). Wrap-around: `999 -> 1` y `1 -> 999`.
- `void irACanal(int canal)`: requiere encendido (`IllegalStateException`) y `canal` en `[1, 999]` (`IllegalArgumentException`).
- `void subirVolumen()`, `void bajarVolumen()`: requieren encendido (`IllegalStateException`), ajustan en rango `[0, 100]` sin desbordar, y desactivan el mute si estaba activo.
- `void toggleMute()`: requiere encendido (`IllegalStateException`).
- `int volumenEfectivo()`: retorna `0` si está apagado o muteado; caso contrario, el volumen actual.
- `boolean estaEncendido()`, `boolean estaMuteado()`, `int canalActual()`, `int volumenActual()`.
