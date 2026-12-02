# Validador de Etiquetas XML Simples

Implementá en el paquete `ar.unrn` la clase `ValidadorTags` con:
- `public static boolean sonTagsBalanceados(String xml)`

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: Igual que con los paréntesis, con una pila de nombres: la apertura se apila, el cierre tiene que coincidir con el tope y la autocerrada no cambia la pila.
type: trace_table
title: "sonTagsBalanceados(\"<a><b/><c></c></a>\")"
operationHeader: Etiqueta
operations: ["<a>", "<b/>", "<c>", "</c>", "</a>"]
columns: ["acción", "pila (base → tope)"]
rows:
  - ["apilar a", "a"]
  - ["autocerrada: nada", "a"]
  - ["apilar c", "a c"]
  - ["coincide con c → desapilar", "a"]
  - ["coincide con a → desapilar", "(vacía) → balanceado"]
```

## Reglas
- Si `xml == null`, lanza `IllegalArgumentException`.
- Analizá todas las etiquetas delimitadas por `<` y `>`:
  - Etiqueta de apertura: `<nombre>` (donde `nombre` no está vacío ni contiene `/`, `<`, `>`, o espacios).
  - Etiqueta de cierre: `</nombre>`.
  - Etiqueta autocerrada: `<nombre/>`.
- Si hay un `<` sin su `>` correspondiente, o un `>` suelto fuera de etiqueta, o un nombre de etiqueta vacío/inválido, retorna `false`.
- Al finalizar, la pila de etiquetas abiertas debe quedar vacía.
