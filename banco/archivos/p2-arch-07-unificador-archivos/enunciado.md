# Unificador de múltiples archivos de texto

Implementá en el paquete `ar.unrn` la clase `UnificadorArchivos` con:

- `public static int unificar(List<Path> origenes, Path destino) throws IOException`

## Reglas
- Si `origenes == null` o `destino == null`, lanzá `IllegalArgumentException`.
- Leé cada archivo de `origenes` en orden (UTF-8) y escribí todas sus líneas en `destino` (UTF-8).
- Retorná la cantidad total de líneas escritas en `destino`.
