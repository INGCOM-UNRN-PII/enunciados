# Comparador simple de archivos línea a línea (diff)

Implementá en el paquete `ar.unrn`:

1. `DiferenciaLinea` (inmutable): `int numeroLinea()` (1-based), `String lineaIzquierda()` (puede ser `null`), `String lineaDerecha()` (puede ser `null`).
2. `ComparadorArchivos`:
   - `public List<DiferenciaLinea> comparar(Path archivoA, Path archivoB) throws IOException`:
     - Si algún `Path` es `null`, lanza `IllegalArgumentException`.
     - Si alguno no existe o es directorio (`!Files.isRegularFile`), lanza `NoSuchFileException`.
     - Lee ambos archivos en paralelo con `Files.newBufferedReader(path, StandardCharsets.UTF_8)` y compara línea a línea.
     - Cuando `lineaA` y `lineaB` difieren (incluyendo cuando un archivo terminó y el otro tiene más líneas), agrega un `DiferenciaLinea(numero, lineaA, lineaB)` a la lista resultado.
