# Objeto Valor Inmutable `HorarioLaboral`

Implementá la clase inmutable `HorarioLaboral` en `ar.unrn` usando `java.time.LocalTime`.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class HorarioLaboral {
    + <<create>> HorarioLaboral(LocalTime, LocalTime)
    + inicio() : LocalTime
    + fin() : LocalTime
    + duracionMinutos() : long
    + incluye(LocalTime) : boolean
    + seSuperpone(HorarioLaboral) : boolean
  }
}
```

## Contratos e invariantes
- Constructor `HorarioLaboral(LocalTime inicio, LocalTime fin)`:
  - Ambos no nulos y `inicio.isBefore(fin)` (si no, `IllegalArgumentException`).
- `LocalTime inicio()`, `LocalTime fin()`.
- `long duracionMinutos()`.
- `boolean incluye(LocalTime hora)`: `hora != null` (`IllegalArgumentException`). Retorna `true` si `!hora.isBefore(inicio) && hora.isBefore(fin)` (intervalo `[inicio, fin)`).
- `boolean seSuperpone(HorarioLaboral otro)`: `otro != null` (`IllegalArgumentException`). Dos intervalos `[a, b)` y `[c, d)` se superponen si `a.isBefore(d) && c.isBefore(b)`.
- Implementá `equals` y `hashCode`.
