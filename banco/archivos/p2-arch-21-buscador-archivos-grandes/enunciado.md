# Buscador de archivos por tamaño mínimo ordenados descendentemente

Implementá en el paquete `ar.unrn`:

1. `ArchivoTamano` (inmutable): `Path rutaRelativa()`, `long bytes()`.
2. `BuscadorPorTamanio`:
   - `public List<ArchivoTamano> buscar(Path raiz, long minBytes) throws IOException`:
     - Valida `raiz != null` y `minBytes >= 0` (`IllegalArgumentException`).
     - Si `!Files.isDirectory(raiz)`, lanza `NoSuchFileException`.
     - Recorre el árbol con `Files.walk(raiz)`, filtra archivos regulares con `Files.size(p) >= minBytes`, guarda `raiz.relativize(p)` y su tamaño, y devuelve la lista ordenada de mayor a menor tamaño (en caso de empate, por ruta lexicográfica).
