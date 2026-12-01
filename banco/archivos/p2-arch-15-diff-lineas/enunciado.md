# Comparador simple de archivos línea a línea (diff)

Implementá en el paquete `ar.unrn`:

1. `DiferenciaLinea` (inmutable): `int numeroLinea()` (1-based), `String lineaIzquierda()` (puede ser `null`), `String lineaDerecha()` (puede ser `null`).
2. `ComparadorArchivos`:
   - `public List<DiferenciaLinea> comparar(Path archivoA, Path archivoB) throws IOException`:
     - Si algún `Path` es `null`, lanza `IllegalArgumentException`.
     - Si alguno no existe o es directorio (`!Files.isRegularFile`), lanza `NoSuchFileException`.
     - Lee ambos archivos en paralelo con `Files.newBufferedReader(path, StandardCharsets.UTF_8)` y compara línea a línea.
     - Cuando `lineaA` y `lineaB` difieren (incluyendo cuando un archivo terminó y el otro tiene más líneas), agrega un `DiferenciaLinea(numero, lineaA, lineaB)` a la lista resultado.

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class ComparadorArchivos {
    + comparar(Path, Path) : List<DiferenciaLinea>
  }
  class DiferenciaLinea {
    + <<create>> DiferenciaLinea(int, String, String)
    + numeroLinea() : int
    + lineaIzquierda() : String
    + lineaDerecha() : String
  }
}
ComparadorArchivos ..> DiferenciaLinea
```
