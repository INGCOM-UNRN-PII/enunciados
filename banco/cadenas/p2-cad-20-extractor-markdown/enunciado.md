# Extractor de Títulos y Enlaces Markdown

Implementá en el paquete `ar.unrn` la clase `ExtractorMarkdown` con:
- `public static List<String> extraerTitulos(String md)`
- `public static List<String> extraerEnlaces(String md)`

## Reglas
- Si `md == null`, ambos métodos lanzan `IllegalArgumentException`.
- `extraerTitulos(md)`: recorre línea por línea. Toda línea que (tras `stripLeading()`) comience con uno a seis `#` seguidos de al menos un espacio (`# `, `## `, etc.) aporta el texto del título recortado (`trim()`), sin los `#`.
- `extraerEnlaces(md)`: extrae todas las URLs de enlaces con formato `[texto](url)` (sin contar enlaces de imagen `![alt](url)`), donde `texto` y `url` no estén vacíos y no contengan saltos de línea. Retorna la lista de URLs en orden de aparición.
