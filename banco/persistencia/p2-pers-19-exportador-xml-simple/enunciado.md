# Exportación e importación XML simple con escape de entidades

Implementá en `ar.unrn` un serializador y deserializador XML simple para un catálogo de libros, escapando y desescapando correctamente `&`, `<`, `>`, `"` y `'`.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class CatalogoXml {
    + exportar(Path, List<Libro>) : void
    + importar(Path) : List<Libro>
  }
  class Libro <<record>>
}
CatalogoXml ..> Libro
```

## Especificación

1. `Libro` (record): `(String isbn, String titulo, int anio)`.
2. `CatalogoXml`:
   - `void exportar(Path archivo, List<Libro> libros)`: genera `<catalogo>` con elementos `<libro isbn="..."> <titulo>...</titulo> <anio>...</anio> </libro>`.
   - `List<Libro> importar(Path archivo)`: lee el XML generado y reconstruye la lista de `Libro` con sus textos desescapados.
   - Podés usar `javax.xml.parsers.DocumentBuilderFactory` o parser propio sobre el formato estricto; `DocumentBuilderFactory` viene incluido en el JDK estándar.
