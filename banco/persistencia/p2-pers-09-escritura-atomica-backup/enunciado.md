# Escritura segura atómica con respaldo (.bak)

Implementá en el paquete `ar.unrn` la clase `EscritorSeguro` que evite archivos truncados ante fallos a mitad de escritura:

- `public void escribirAtomico(Path destino, String contenido)`:
  1. Crea directorios padres si hace falta.
  2. Si `destino` ya existe, copia su contenido actual a `<nombre>.bak` en el mismo directorio (`REPLACE_EXISTING`).
  3. Escribe `contenido` en UTF-8 en un archivo temporal en el mismo directorio.
  4. Mueve el temporal sobre `destino` (`ATOMIC_MOVE` con fallback a `REPLACE_EXISTING` si el sistema de archivos no soporta `ATOMIC_MOVE`).
- `public boolean restaurarBackup(Path destino)`: si existe `<nombre>.bak`, lo restaura sobre `destino` y devuelve `true`; si no existe el `.bak`, devuelve `false`.
