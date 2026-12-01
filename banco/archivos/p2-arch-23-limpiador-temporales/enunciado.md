# Limpiador recursivo de archivos temporales y reporte de espacio

Implementá en el paquete `ar.unrn`:

1. `ResumenLimpieza` (inmutable): `int archivosEliminados()`, `long bytesLiberados()`.
2. `LimpiadorTemporales`:
   - `public ResumenLimpieza limpiar(Path raiz, Set<String> extensiones) throws IOException`:
     - Valida `raiz != null` y `extensiones != null && !extensiones.isEmpty()` (`IllegalArgumentException`).
     - Si `!Files.isDirectory(raiz)`, lanza `NoSuchFileException`.
     - Normaliza las extensiones a minúsculas sin punto inicial (ej. `".TMP"` -> `"tmp"`).
     - Recorre `raiz` con `Files.walk(raiz)` y elimina (`Files.deleteIfExists`) todo archivo regular cuya extensión coincida, acumulando cantidad y bytes liberados antes de borrarlo.
