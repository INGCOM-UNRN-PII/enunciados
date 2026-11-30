# Compresión y descompresión RLE

Implementá en el paquete `ar.unrn` la clase `CompresorRle` con:

- `public static String comprimir(String texto)`
- `public static String descomprimir(String comprimido)`

## Reglas
- Si el parámetro es `null`, lanzá `IllegalArgumentException`.
- Si el parámetro es `""`, ambos métodos retornan `""`.
- `comprimir`: si `texto` contiene dígitos (`Character.isDigit`), lanzá `IllegalArgumentException`. Agrupá caracteres consecutivos iguales como `<cantidad><caracter>` (ej: `"aaabbc"` -> `"3a2b1c"`).
- `descomprimir`: lee pares `<enteroPositivo><caracter>` (el entero puede tener más de un dígito, ej: `"12a"` -> 12 `'a'`). Si el formato es inválido (ej: termina en dígitos sin carácter, empieza sin dígitos o cantidad `<= 0`), lanzá `IllegalArgumentException`.
