# Conteo de archivos por extensión en árbol de directorios

Implementá `AnalizadorExtensiones` en `ar.unrn`:

- `public Map<String, Long> contarPorExtension(Path raiz) throws IOException`:
  - Valida `raiz != null` (`IllegalArgumentException`) y que sea un directorio existente (`Files.isDirectory(raiz)`, sino `NoSuchFileException`).
  - Recorre el árbol completo con `Files.walk(raiz)` (usando `try-with-resources` sobre el `Stream<Path>`).
  - Considera únicamente archivos regulares (`Files.isRegularFile`).
  - Extrae la extensión en minúsculas (lo que sigue al último `.` si existe y no es el primer ni último carácter del nombre); si no tiene extensión, usa `"sin_extension"`.
  - Devuelve un `Map<String, Long>` con la cantidad de archivos por cada extensión encontrada.

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class AnalizadorExtensiones {
    + contarPorExtension(Path) : Map<String, Long>
  }
}
```
