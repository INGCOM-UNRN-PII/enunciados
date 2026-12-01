# Normalizador de saltos de línea y encoding

Implementá en el paquete `ar.unrn`:

1. Enum `FormatoSalto`: `LF` (`"\n"`), `CRLF` (`"\r\n"`).
2. `NormalizadorTexto`:
   - `public void normalizar(Path origen, Charset charsetOrigen, Path destino, Charset charsetDestino, FormatoSalto salto) throws IOException`:
     - Valida que ningún parámetro sea `null` (`IllegalArgumentException`) y que `origen` sea un archivo regular (`NoSuchFileException`).
     - Lee `origen` con `charsetOrigen` y escribe en `destino` con `charsetDestino`, reemplazando cualquier secuencia de fin de línea (`\r\n`, `\r`, `\n`) por `salto.secuencia()`.
     - Si el archivo no está vacío y terminaba con salto de línea, conserva un salto final; si no terminaba con salto, no agrega uno extra (o usá lectura por líneas/caracteres preservando el contenido exacto salvo el separador).
     - En concreto: reemplazá `\r\n` por `\n`, luego `\r` por `\n`, y si `salto == FormatoSalto.CRLF`, reemplazá `\n` por `\r\n`.

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  enum FormatoSalto {
    LF
    CRLF
    + secuencia() : String
  }
  class NormalizadorTexto {
    + normalizar(Path, Charset, Path, Charset, FormatoSalto) : void
  }
}
NormalizadorTexto ..> FormatoSalto
```
