# Analizador de frecuencia de palabras

Implementá en el paquete `ar.unrn` la clase `AnalizadorPalabras` con:

- `public static int contarPalabrasUnicas(String texto)`
- `public static String palabraMasFrecuente(String texto)`

## Reglas
- Considerá palabras a secuencias contiguas de letras o dígitos (`Character.isLetterOrDigit`), convertidas a minúsculas (`Locale.ROOT`).
- `contarPalabrasUnicas`: si `texto` es `null` o no tiene palabras, retorna `0`.
- `palabraMasFrecuente`: si `texto` es `null` o no tiene palabras, lanzá `IllegalArgumentException`. En caso de empate de frecuencia máxima, retorná la palabra lexicográficamente menor (`compareTo`).
