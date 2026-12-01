# Facade — Sistema de cine en casa

Implementá el patrón **Facade** en `ar.unrn` para simplificar el encendido y apagado coordinado de múltiples subsistemas de un cine en casa.

## Especificación

1. Subsistemas:
   - `Proyector`: `encender()`, `apagar()`, `boolean encendido()`, `String entrada()`, `void seleccionarEntrada(String entrada)`.
   - `SistemaAudio`: `encender()`, `apagar()`, `boolean encendido()`, `int volumen()`, `void fijarVolumen(int nivel)`.
   - `LucesSala`: `atenuar(int porcentaje)`, `encenderAlMaximo()`, `int intensidad()`.
2. `FachadaCineEnCasa`:
   - Constructor `FachadaCineEnCasa(Proyector proyector, SistemaAudio audio, LucesSala luces)`.
   - `void iniciarPelicula(String entrada)`: atenúa luces al 15%, enciende proyector y fija `entrada`, enciende audio y fija volumen en 60.
   - `void finalizarPelicula()`: apaga proyector, apaga audio y enciende luces al máximo (100%).
