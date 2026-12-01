# Merge externo de dos archivos ordenados

Implementá `MezcladorOrdenado` en `ar.unrn`:

- `public int mezclar(Path entradaA, Path entradaB, Path salida, boolean deduplicar) throws IOException`:
  - Valida rutas no nulas (`IllegalArgumentException`) y existencia de `entradaA` y `entradaB` (`NoSuchFileException`).
  - Lee `entradaA` y `entradaB` (que ya están ordenados lexicográficamente línea a línea según `String.compareTo`) sin cargar ambos archivos completos en memoria, haciendo merge de dos vías con `BufferedReader` y escribiendo en `salida` con `BufferedWriter` (`UTF-8`, `\n`).
  - Si `deduplicar` es `true`, omite líneas iguales a la última línea escrita.
  - Devuelve la cantidad total de líneas escritas en `salida`.

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class MezcladorOrdenado {
    + mezclar(Path, Path, Path, boolean) : int
  }
}
```
