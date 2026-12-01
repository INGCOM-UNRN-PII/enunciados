# Exportación e importación XML simple con escape de entidades

Implementá en `ar.unrn` un serializador y deserializador XML simple para un catálogo de libros, escapando y desescapando correctamente `&`, `<`, `>`, `"` y `'`.

## Especificación

1. `Libro` (record): `(String isbn, String titulo, int anio)`.
2. `CatalogoXml`:
   - `void exportar(Path archivo, List<Libro> libros)`: genera `<catalogo>` con elementos `<libro isbn="..."> <titulo>...</titulo> <anio>...</anio> </libro>`.
   - `List<Libro> importar(Path archivo)`: lee el XML generado y reconstruye la lista de `Libro` con sus textos desescapados.
   - Podés usar `javax.xml.parsers.DocumentBuilderFactory` o parser propio sobre el formato estricto; `DocumentBuilderFactory` viene incluido en el JDK estándar.
