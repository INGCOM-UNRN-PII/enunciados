# Sincronización incremental de archivos nuevos

Implementá en el paquete `ar.unrn` la clase `SincronizadorDirectorio` con:

- `public static int copiarNuevos(Path origenDir, Path destinoDir) throws IOException`

## Reglas
- Si `origenDir == null` o `destinoDir == null` o `!Files.isDirectory(origenDir)`, lanzá `IllegalArgumentException`.
- Si `destinoDir` no existe, crealo (`Files.createDirectories`). Si existe y no es directorio, lanzá `IllegalArgumentException`.
- Recorré los archivos regulares directos de `origenDir` (no recursivo).
- Si en `destinoDir` no existe un archivo con el mismo nombre, copialo allí. No sobrescribas archivos existentes.
- Retorná la cantidad de archivos copiados.
