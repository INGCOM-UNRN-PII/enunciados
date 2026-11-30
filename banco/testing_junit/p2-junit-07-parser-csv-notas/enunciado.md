# Parser de Actas de Notas CSV

Implementá `ParserNotas` y el record `ActaAlumno` en `ar.unrn`.

## Especificación
- `ActaAlumno(String legajo, String nombre, double promedio, boolean aprobado)`.
- `List<ActaAlumno> parsear(List<String> lineas)`:
  - Cada línea tiene formato `legajo;nombre;nota1;nota2;nota3`.
  - Ignorá líneas en blanco.
  - Notas válidas en rango `[0.0, 10.0]`.
  - `promedio`: promedio aritmético redondeado a 2 decimales.
  - `aprobado`: `true` si `promedio >= 6.0` y ninguna nota individual es `< 4.0`.
  - Si alguna línea tiene cantidad incorrecta de columnas o valores inválidos, lanzá `IllegalArgumentException`.
