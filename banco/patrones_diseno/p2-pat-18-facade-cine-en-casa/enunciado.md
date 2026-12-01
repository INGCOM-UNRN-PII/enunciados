# Facade — Sistema de cine en casa

Implementá el patrón **Facade** en `ar.unrn` para simplificar el encendido y apagado coordinado de múltiples subsistemas de un cine en casa.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class FachadaCineEnCasa {
    + <<create>> FachadaCineEnCasa(Proyector, SistemaAudio, LucesSala)
    + iniciarPelicula(String) : void
    + finalizarPelicula() : void
  }
  class LucesSala {
    + atenuar(int) : void
    + encenderAlMaximo() : void
    + intensidad() : int
  }
  class Proyector {
    + encender() : void
    + apagar() : void
    + encendido() : boolean
    + entrada() : String
    + seleccionarEntrada(String) : void
  }
  class SistemaAudio {
    + encender() : void
    + apagar() : void
    + encendido() : boolean
    + volumen() : int
    + fijarVolumen(int) : void
  }
}
FachadaCineEnCasa ..> LucesSala
FachadaCineEnCasa ..> Proyector
FachadaCineEnCasa ..> SistemaAudio
```

## Especificación

1. Subsistemas:
   - `Proyector`: `encender()`, `apagar()`, `boolean encendido()`, `String entrada()`, `void seleccionarEntrada(String entrada)`.
   - `SistemaAudio`: `encender()`, `apagar()`, `boolean encendido()`, `int volumen()`, `void fijarVolumen(int nivel)`.
   - `LucesSala`: `atenuar(int porcentaje)`, `encenderAlMaximo()`, `int intensidad()`.
2. `FachadaCineEnCasa`:
   - Constructor `FachadaCineEnCasa(Proyector proyector, SistemaAudio audio, LucesSala luces)`.
   - `void iniciarPelicula(String entrada)`: atenúa luces al 15%, enciende proyector y fija `entrada`, enciende audio y fija volumen en 60.
   - `void finalizarPelicula()`: apaga proyector, apaga audio y enciende luces al máximo (100%).
