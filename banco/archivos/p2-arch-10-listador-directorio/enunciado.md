# Explorador de archivos por extensión en un directorio

Implementá en el paquete `ar.unrn` la clase `ExploradorDirectorio` con:

- `public static List<String> listarPorExtension(Path directorio, String extension) throws IOException`
- `public static long tamanoTotalBytes(Path directorio) throws IOException`

## Reglas
- Si `directorio == null` o no es un directorio (`!Files.isDirectory`), lanzá `IllegalArgumentException`.
- `listarPorExtension`: si `extension == null || extension.isBlank()`, lanzá `IllegalArgumentException`. Buscá archivos regulares directos (no recursivo) cuyo nombre termine en `"." + extension` (sin punto inicial si no lo trae; si lo trae, normalizá), sin distinguir mayúsculas/minúsculas. Retorná sus nombres (`getFileName().toString()`) ordenados alfabéticamente.
- `tamanoTotalBytes`: suma `Files.size(p)` de todos los archivos regulares directos en `directorio`.
