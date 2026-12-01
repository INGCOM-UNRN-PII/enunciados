# Termostato de Climatización

Implementá la clase `Termostato` en `ar.unrn` que controle la temperatura objetivo dentro de un rango permitido.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class Termostato {
    + <<create>> Termostato(double, double, double)
    + encender() : void
    + apagar() : void
    + estaEncendido() : boolean
    + fijarObjetivo(double) : void
    + actualizarTemperaturaAmbiente(double) : void
    + necesitaCalefaccion() : boolean
    + necesitaRefrigeracion() : boolean
    + temperaturaActual() : double
    + temperaturaObjetivo() : double
  }
}
```

## Requisitos
- Constructor `Termostato(double temperaturaInicial, double minObjetivo, double maxObjetivo)`:
  - `minObjetivo < maxObjetivo` (si no, `IllegalArgumentException`).
  - Inicia apagado, con `temperaturaObjetivo` igual al punto medio `(minObjetivo + maxObjetivo) / 2.0`.
- `void encender()` y `void apagar()`.
- `boolean estaEncendido()`.
- `void fijarObjetivo(double objetivo)`: si `objetivo < minObjetivo || objetivo > maxObjetivo`, lanzá `IllegalArgumentException`.
- `void actualizarTemperaturaAmbiente(double nuevaTemp)`.
- `boolean necesitaCalefaccion()`: `true` solo si está encendido y `temperaturaActual < temperaturaObjetivo - 0.5`.
- `boolean necesitaRefrigeracion()`: `true` solo si está encendido y `temperaturaActual > temperaturaObjetivo + 0.5`.
- `double temperaturaActual()` y `double temperaturaObjetivo()`.
