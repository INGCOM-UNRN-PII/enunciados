# Reloj Digital

Implementá la clase `RelojDigital` en el paquete `ar.unrn` que modele un reloj en formato 24 horas (`00:00:00` a `23:59:59`).

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class RelojDigital {
    + <<create>> RelojDigital()
    + <<create>> RelojDigital(int, int, int)
    + tick() : void
    + adelantarMinutos(int) : void
    + reiniciar() : void
    + horas() : int
    + minutos() : int
    + segundos() : int
    + formatear() : String
  }
}
```

## Requisitos
- Constructor `RelojDigital(int horas, int minutos, int segundos)`:
  - Precondiciones: `horas` en `[0, 23]`, `minutos` en `[0, 59]`, `segundos` en `[0, 59]`. Caso contrario, lanzá `IllegalArgumentException`.
- Constructor sin parámetros `RelojDigital()` que inicialice en `00:00:00`.
- `void tick()`: avanza un segundo. Si llega a 60 segundos, incrementa minutos; si llega a 60 minutos, incrementa horas; si llega a 24 horas, vuelve a `00:00:00`.
- `void adelantarMinutos(int minutos)`: precondición `minutos >= 0` (si no, `IllegalArgumentException`). Avanza la cantidad de minutos indicada respetando el desborde de horas y días.
- `void reiniciar()`: vuelve el reloj a `00:00:00`.
- `int horas()`, `int minutos()`, `int segundos()`.
- `String formatear()`: retorna la hora en formato `"HH:MM:SS"` con ceros a la izquierda.
