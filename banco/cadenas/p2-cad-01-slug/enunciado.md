# Generador de slugs URL

Implementá en el paquete `ar.unrn` la clase `GeneradorSlug` con:

- `public static String aSlug(String texto)`

## Reglas
- Si `texto` es `null` o está en blanco, lanzá `IllegalArgumentException`.
- Convertí el texto a minúsculas (`Locale.ROOT`).
- Normalizá vocales acentuadas (`á,é,í,ó,ú,ü` -> `a,e,i,o,u,u`) y `ñ` -> `n` (podés usar `Normalizer.normalize` o mapeo explícito).
- Reemplazá cualquier secuencia de caracteres que no sean `[a-z0-9]` por un único `'-'`.
- Eliminá guiones `'-'` al inicio y al final. Si el resultado queda vacío, lanzá `IllegalArgumentException`.
