# Buscador de subcadenas en archivo con número de línea

Implementá en el paquete `ar.unrn` la clase `BuscadorEnArchivo` con:

- `public static List<String> buscarLineas(Path archivo, String subcadena, boolean ignorarMayusculas) throws IOException`

## Reglas
- Si `archivo == null` o `subcadena == null || subcadena.isEmpty()`, lanzá `IllegalArgumentException`.
- Leé el archivo en UTF-8 línea por línea (numeradas desde `1`).
- Retorná una lista con las coincidencias en formato `"<numeroLinea>: <contenidoLinea>"`.
