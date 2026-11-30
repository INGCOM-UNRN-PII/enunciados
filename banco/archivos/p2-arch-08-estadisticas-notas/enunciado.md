# Estadísticas de notas desde archivo TSV

Implementá en el paquete `ar.unrn` la clase `ProcesadorNotas` con:

- `public static double promedioGeneral(Path archivoTsv) throws IOException`
- `public static int exportarAprobados(Path origenTsv, Path destinoTsv) throws IOException`

## Reglas
- Formato TSV (separado por `'	'`): `legajo	nombre	nota` (sin encabezado; se ignoran líneas en blanco).
- Si una línea no tiene 3 columnas o `nota` no es un `double` válido en `[0, 10]`, lanzá `IllegalArgumentException`.
- `promedioGeneral`: retorna el promedio de todas las notas (o `0.0` si no hay alumnos).
- `exportarAprobados`: escribe en `destinoTsv` (UTF-8) las líneas de alumnos con `nota >= 6.0` y retorna cuántos aprobó.
