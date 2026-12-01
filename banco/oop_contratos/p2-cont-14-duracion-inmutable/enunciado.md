# Objeto Valor Inmutable `Duracion`

Implementá la clase inmutable `Duracion` en `ar.unrn` que represente duraciones no negativas con precisión de segundos e implemente `Comparable<Duracion>`.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class Duracion {
    + {static} deSegundos(long) : Duracion
    + {static} deMinutos(long) : Duracion
    + {static} deHMS(int, int, int) : Duracion
    + totalSegundos() : long
    + sumar(Duracion) : Duracion
    + restar(Duracion) : Duracion
    + escalar(int) : Duracion
    + formatear() : String
    + compareTo(Duracion) : int
  }
}
interface Comparable #f4f4f4
Comparable <|.. Duracion
```

## Contratos e invariantes
- Fábricas:
  - `Duracion.deSegundos(long segundos)`: `segundos >= 0` (`IllegalArgumentException`).
  - `Duracion.deMinutos(long minutos)`: `minutos >= 0` (`IllegalArgumentException`).
  - `Duracion.deHMS(int horas, int minutos, int segundos)`: todos `>= 0` (`IllegalArgumentException`).
- `long totalSegundos()`.
- `Duracion sumar(Duracion otra)`: `otra != null` (`IllegalArgumentException`).
- `Duracion restar(Duracion otra)`: `otra != null` (`IllegalArgumentException`); si `otra.totalSegundos() > this.totalSegundos()`, lanzá `IllegalArgumentException`.
- `Duracion escalar(int factor)`: `factor >= 0` (`IllegalArgumentException`).
- `String formatear()`: retorna `"HH:MM:SS"` (horas puede superar 24, con mínimo 2 dígitos).
- Implementá `compareTo`, `equals` y `hashCode`.
