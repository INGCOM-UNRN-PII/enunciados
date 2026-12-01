# Verificador de palíndromos con pila y cola

Implementá en el paquete `ar.unrn` la clase `VerificadorPalindromo` con el método estático:

- `public static boolean esPalindromo(String texto)`

Debe verificar si `texto` es un palíndromo utilizando explícitamente una pila y una cola (`ArrayDeque`).

## Reglas

- Ignorá todos los caracteres que no sean letras o dígitos (`Character.isLetterOrDigit(c)`).
- Compará sin distinguir mayúsculas de minúsculas (`Character.toLowerCase(c)`).
- Si `texto == null`, lanza `IllegalArgumentException`.
- Una cadena vacía o sin caracteres alfanuméricos se considera palíndromo (`true`).
