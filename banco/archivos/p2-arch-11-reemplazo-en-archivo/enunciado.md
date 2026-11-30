# Reemplazo de texto en archivo

Implementá en el paquete `ar.unrn` la clase `ReemplazadorArchivo` con:

- `public static int reemplazarTexto(Path origen, Path destino, String buscar, String reemplazo) throws IOException`

## Reglas
- Si algún parámetro es `null` o `buscar.isEmpty()`, lanzá `IllegalArgumentException`.
- Leé `origen` en UTF-8, reemplazá todas las ocurrencias literales de `buscar` por `reemplazo` en cada línea y escribí el resultado en `destino` (UTF-8).
- Retorná la cantidad total de ocurrencias reemplazadas.
