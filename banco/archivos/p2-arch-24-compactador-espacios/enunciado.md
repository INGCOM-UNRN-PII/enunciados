# Compactador de espacios en blanco en archivos de texto

Implementá `CompactadorEspacios` en `ar.unrn`:

- `public int compactar(Path origen, Path destino, boolean omitirVacias) throws IOException`:
  - Valida `origen != null` y `destino != null` (`IllegalArgumentException`), y que `origen` sea un archivo regular (`NoSuchFileException`).
  - Lee `origen` línea por línea con `BufferedReader` (`UTF-8`).
  - A cada línea le elimina espacios al inicio y al final (`trim()`) y reemplaza cualquier secuencia interna de espacios/tabs (`\\s+`) por un único espacio `" "`.
  - Si `omitirVacias` es `true` y la línea resultante quedó vacía, no la escribe en `destino`.
  - Escribe las líneas resultantes en `destino` (`BufferedWriter`, `UTF-8`, `\n`) y devuelve la cantidad de líneas escritas.
