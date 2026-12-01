# Merge externo de dos archivos ordenados

Implementá `MezcladorOrdenado` en `ar.unrn`:

- `public int mezclar(Path entradaA, Path entradaB, Path salida, boolean deduplicar) throws IOException`:
  - Valida rutas no nulas (`IllegalArgumentException`) y existencia de `entradaA` y `entradaB` (`NoSuchFileException`).
  - Lee `entradaA` y `entradaB` (que ya están ordenados lexicográficamente línea a línea según `String.compareTo`) sin cargar ambos archivos completos en memoria, haciendo merge de dos vías con `BufferedReader` y escribiendo en `salida` con `BufferedWriter` (`UTF-8`, `\n`).
  - Si `deduplicar` es `true`, omite líneas iguales a la última línea escrita.
  - Devuelve la cantidad total de líneas escritas en `salida`.
