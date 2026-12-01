# Repositorio en archivo con control de concurrencia optimista

Implementá en `ar.unrn` un repositorio de documentos persistido en archivo que utilice versionado optimista para detectar actualizaciones concurrentes obsoletas.

## Especificación

1. `ConflictoVersionException` (checked o runtime exception — usá `RuntimeException`).
2. `DocumentoVersionado` (record): `(String id, String contenido, int version)`.
3. `RepositorioVersionadoArchivo`:
   - Constructor `RepositorioVersionadoArchivo(Path archivo)`.
   - `DocumentoVersionado crear(String id, String contenido)`: crea con `version = 1` y persiste; si el `id` ya existe lanza `IllegalStateException`.
   - `Optional<DocumentoVersionado> leer(String id)`.
   - `DocumentoVersionado actualizar(String id, String nuevoContenido, int versionEsperada)`:
     - Si el `id` no existe lanza `IllegalArgumentException`.
     - Si la versión actual en disco no coincide con `versionEsperada` lanza `ConflictoVersionException`.
     - Si coincide, incrementa `version` en 1, persiste y devuelve el nuevo `DocumentoVersionado`.
