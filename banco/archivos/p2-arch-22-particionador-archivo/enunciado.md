# Particionador de archivo de texto por cantidad de líneas

Implementá `ParticionadorArchivo` en `ar.unrn`:

- `public List<Path> particionar(Path origen, Path directorioSalida, int maxLineasPorParte) throws IOException`:
  - Valida `origen != null`, `directorioSalida != null`, `maxLineasPorParte >= 1` (`IllegalArgumentException`).
  - Si `!Files.isRegularFile(origen)`, lanza `NoSuchFileException`.
  - Crea `directorioSalida` si no existe (`Files.createDirectories`).
  - Divide `origen` en archivos llamados `parte-001.txt`, `parte-002.txt`, ..., cada uno con a lo sumo `maxLineasPorParte` líneas (`BufferedReader` / `BufferedWriter` en `UTF-8`).
  - Si `origen` está vacío (0 líneas), devuelve una lista vacía sin crear archivos de parte.

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class ParticionadorArchivo {
    + particionar(Path, Path, int) : List<Path>
  }
}
```
