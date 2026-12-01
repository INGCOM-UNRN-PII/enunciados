# Control Remoto de Televisor

Implementá la clase `ControlRemoto` en `ar.unrn` que controle encendido, canal (`1..999`), volumen (`0..100`) y mute.

## Requisitos
- Inicia apagado, canal `1`, volumen `20`, sin mute.
- `void toggleEncendido()`.
- `void subirCanal()`, `void bajarCanal()`: solo actúan si está encendido (si está apagado, lanzá `IllegalStateException`). Wrap-around: `999 -> 1` y `1 -> 999`.
- `void irACanal(int canal)`: requiere encendido (`IllegalStateException`) y `canal` en `[1, 999]` (`IllegalArgumentException`).
- `void subirVolumen()`, `void bajarVolumen()`: requieren encendido (`IllegalStateException`), ajustan en rango `[0, 100]` sin desbordar, y desactivan el mute si estaba activo.
- `void toggleMute()`: requiere encendido (`IllegalStateException`).
- `int volumenEfectivo()`: retorna `0` si está apagado o muteado; caso contrario, el volumen actual.
- `boolean estaEncendido()`, `boolean estaMuteado()`, `int canalActual()`, `int volumenActual()`.
