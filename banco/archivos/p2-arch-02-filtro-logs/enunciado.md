# Filtro de archivos de log por nivel

Implementá en el paquete `ar.unrn` la clase `FiltradorLogs` con:

- `public static int filtrarPorNivel(Path origen, Path destino, String nivel) throws IOException`

## Reglas
- Si `origen == null`, `destino == null` o `nivel == null || nivel.isBlank()`, lanzá `IllegalArgumentException`.
- Leé `origen` en UTF-8 y escribí en `destino` (UTF-8, sobrescribiendo si existe) únicamente las líneas que comiencen con `"[" + nivel.trim().toUpperCase() + "]"` (sin distinguir mayúsculas/minúsculas en el prefijo de la línea).
- Retorná la cantidad de líneas escritas.
