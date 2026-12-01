# Índice invertido de documentos persistido en disco

Implementá en `ar.unrn` un índice invertido que indexe documentos de texto, persista el índice en un archivo y permita recargarlo y hacer búsquedas por múltiples términos (AND).

## Especificación

1. `IndiceInvertidoDisco`:
   - Constructor `IndiceInvertidoDisco(Path archivoIndice)`: si el archivo ya existe, carga su contenido; si no existe, inicia vacío.
   - `void indexar(String docId, String contenido)`: tokeniza `contenido` en minúsculas separando por caracteres no alfanuméricos (`[^a-zA-Z0-9áéíóúñÁÉÍÓÚÑ]+`), asocia cada palabra no vacía con `docId` y persiste el índice en disco.
   - `Set<String> buscarTodos(List<String> palabras)`: devuelve los `docId` que contienen **todas** las palabras indicadas (case-insensitive). Si la lista está vacía devuelve `Set.of()`.
   - Formato en archivo: una línea por término `termino=doc1,doc2,...` ordenado alfabéticamente.
