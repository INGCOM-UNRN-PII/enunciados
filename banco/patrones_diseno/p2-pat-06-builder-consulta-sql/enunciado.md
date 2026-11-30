# Builder — Constructor fluido de consultas SQL

Implementá el patrón **Builder** en `ar.unrn` para construir una clase inmutable `ConsultaSql` de forma fluida y segura.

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
