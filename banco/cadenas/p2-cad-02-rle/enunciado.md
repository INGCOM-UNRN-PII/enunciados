# Compresión y descompresión RLE

Implementá en el paquete `ar.unrn` la clase `CompresorRle` con:

- `public static String comprimir(String texto)`
- `public static String descomprimir(String comprimido)`

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: `comprimir("aaabbc")`: se recorre agrupando las repeticiones consecutivas y cada grupo se escribe como `<cantidad><carácter>`.
type: trace_table
title: "comprimir(\"aaabbc\")"
operationHeader: Grupo
operations: ["1", "2", "3"]
columns: ["carácter", "repeticiones", "salida acumulada"]
rows:
  - ["a", 3, "3a"]
  - ["b", 2, "3a2b"]
  - ["c", 1, "3a2b1c"]
```

## Reglas
- Si el parámetro es `null`, lanzá `IllegalArgumentException`.
- Si el parámetro es `""`, ambos métodos retornan `""`.
- `comprimir`: si `texto` contiene dígitos (`Character.isDigit`), lanzá `IllegalArgumentException`. Agrupá caracteres consecutivos iguales como `<cantidad><caracter>` (ej: `"aaabbc"` -> `"3a2b1c"`).
- `descomprimir`: lee pares `<enteroPositivo><caracter>` (el entero puede tener más de un dígito, ej: `"12a"` -> 12 `'a'`). Si el formato es inválido (ej: termina en dígitos sin carácter, empieza sin dígitos o cantidad `<= 0`), lanzá `IllegalArgumentException`.
