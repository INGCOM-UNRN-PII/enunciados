# Validador de Etiquetas XML Simples

Implementá en el paquete `ar.unrn` la clase `ValidadorTags` con:
- `public static boolean sonTagsBalanceados(String xml)`

## Reglas
- Si `xml == null`, lanza `IllegalArgumentException`.
- Analizá todas las etiquetas delimitadas por `<` y `>`:
  - Etiqueta de apertura: `<nombre>` (donde `nombre` no está vacío ni contiene `/`, `<`, `>`, o espacios).
  - Etiqueta de cierre: `</nombre>`.
  - Etiqueta autocerrada: `<nombre/>`.
- Si hay un `<` sin su `>` correspondiente, o un `>` suelto fuera de etiqueta, o un nombre de etiqueta vacío/inválido, retorna `false`.
- Al finalizar, la pila de etiquetas abiertas debe quedar vacía.
