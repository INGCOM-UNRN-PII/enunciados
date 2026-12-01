# Parser de archivos de configuración por bloques (estilo INI)

Implementá en el paquete `ar.unrn`:

1. `FormatoIniException` (checked, hereda de `Exception`).
2. `ParserBloquesIni`:
   - `public Map<String, Map<String, String>> parsear(Path archivo) throws IOException, FormatoIniException`:
     - Valida `archivo != null` (`IllegalArgumentException`) y existencia (`NoSuchFileException`).
     - Lee línea por línea con `BufferedReader` (`UTF-8`):
       - Ignora líneas vacías/en blanco y comentarios que empiecen con `#` o `;` (tras `trim()`).
       - Si la línea empieza con `[` y termina con `]`, extrae el nombre de sección (no vacío, sino `FormatoIniException`).
       - Si la línea contiene `=`, extrae `clave` (no vacía) y `valor`. Si no hay sección activa todavía, lanza `FormatoIniException`.
       - Cualquier otra línea sin `=` o mal cerrada lanza `FormatoIniException` indicando el número de línea.

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class ParserBloquesIni {
    + parsear(Path) : Map<String, Map<String, String>>
  }
  class FormatoIniException <<exception>>
}
class Exception #f4f4f4
Exception <|-- FormatoIniException
```
