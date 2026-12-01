# Builder — Constructor fluido de consultas SQL

Implementá el patrón **Builder** en `ar.unrn` para construir una clase inmutable `ConsultaSql` de forma fluida y segura.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class Builder {
    + seleccionar(String...) : Builder
    + donde(String) : Builder
    + ordenarPor(String) : Builder
    + limite(int) : Builder
    + construir() : ConsultaSql
  }
  class ConsultaSql {
    + {static} desde(String) : Builder
    + toSql() : String
  }
}
Builder ..> ConsultaSql
ConsultaSql ..> Builder
```

## Especificación

1. `ConsultaSql` (clase inmutable):
   - Constructor privado.
   - `static Builder desde(String tabla)` (valida `tabla` no nula ni en blanco).
   - `String toSql()`: genera `"SELECT <cols> FROM <tabla>"` (si no se especificaron columnas, usa `"*"`), agregando opcionalmente `" WHERE <cond1> AND <cond2>..."`, `" ORDER BY <orden>"`, y `" LIMIT <limite>"`.
2. `ConsultaSql.Builder`:
   - `Builder seleccionar(String... columnas)`
   - `Builder donde(String condicion)` (se pueden encadenar múltiples `donde`, uniéndose con `AND`)
   - `Builder ordenarPor(String columna)`
   - `Builder limite(int limite)` (`limite > 0`, si no `IllegalArgumentException`)
   - `ConsultaSql construir()`
