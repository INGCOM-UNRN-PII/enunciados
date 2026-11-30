# Validador de cantidad de columnas en CSV

Implementá en el paquete `ar.unrn` la clase `ValidadorCsv` con:

- `public static List<Integer> validarColumnas(Path archivo, int columnasEsperadas) throws IOException`

## Reglas
- Si `archivo == null` o `columnasEsperadas <= 0`, lanzá `IllegalArgumentException`.
- Leé el archivo en UTF-8 línea por línea (numeradas desde `1`).
- Ignorá líneas en blanco (no se reportan como error).
- Para cada línea no vacía, separá por `','` (`split(",", -1)`). Si la cantidad de columnas es distinta a `columnasEsperadas`, agregá el número de línea a la lista resultado.
