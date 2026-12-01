# Objeto Valor Inmutable `RangoFechas`

Implementá `RangoFechas` en `ar.unrn` garantizando el invariante `desde <= hasta`.

## 🧩 Diagrama de clases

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
    + desde() : LocalDate
    + hasta() : LocalDate
    + contiene(LocalDate) : boolean
    + seSolapaCon(RangoFechas) : boolean
    + diasTotales() : long
    + extenderHasta(LocalDate) : RangoFechas
  }
}
```

## Contrato
- Constructor `RangoFechas(LocalDate desde, LocalDate hasta)`:
  - Ninguna fecha puede ser `null` y `!desde.isAfter(hasta)` (si falla, `IllegalArgumentException`).
- `boolean contiene(LocalDate fecha)`: inclusive ambos extremos.
- `boolean seSolapaCon(RangoFechas otro)`: `true` si comparten al menos un día.
- `long diasTotales()`: cantidad de días inclusivos (ej. mismo día = 1).
- `RangoFechas extenderHasta(LocalDate nuevaHasta)`: devuelve un nuevo `RangoFechas` si `nuevaHasta` es posterior o igual a `hasta` (si es anterior, `IllegalArgumentException`).
