# Copia segura sin sobrescribir

Implementá en el paquete `ar.unrn` la clase `CopiadorSeguro` con:

- `public static void copiarSinSobrescribir(Path origen, Path destino) throws IOException`

## Reglas
- Si `origen == null` o `destino == null`, lanzá `IllegalArgumentException`.
- Si `origen` no existe o no es un archivo regular, lanzá `NoSuchFileException`.
- Si `destino` ya existe, lanzá `FileAlreadyExistsException`.
- Si el directorio padre de `destino` no existe, crealo automáticamente (`Files.createDirectories`).
- Copiá el contenido de `origen` a `destino`.
