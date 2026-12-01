# Rango de fechas con invariante validado

Implementá en el paquete `ar.unrn`:

1. `RangoInvalidoException` (unchecked, hereda de `RuntimeException`).
2. `RangoFechas` con:
   - Constructor `public RangoFechas(LocalDate inicio, LocalDate fin)` (si alguno es `null` o `inicio.isAfter(fin)`, lanzá `RangoInvalidoException`).
   - `public boolean contiene(LocalDate fecha)` (si `fecha == null`, lanzá `IllegalArgumentException`; incluye extremos).
   - `public long diasInclusivos()` (cantidad de días entre `inicio` y `fin` inclusive, ej. mismo día = `1`).

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class RangoFechas {
    + <<create>> RangoFechas(LocalDate, LocalDate)
    + contiene(LocalDate) : boolean
    + diasInclusivos() : long
  }
  class RangoInvalidoException <<exception>>
}
class RuntimeException #f4f4f4
RuntimeException <|-- RangoInvalidoException
```
