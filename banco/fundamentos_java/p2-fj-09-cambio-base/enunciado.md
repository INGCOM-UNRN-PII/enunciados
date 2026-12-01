# Conversor de Base Numérica

Implementá en el paquete `ar.unrn` la clase `ConversorBase` con:
- `public static String aBase(int numero, int base)`
- `public static int desdeBase(String texto, int base)`

## Reglas
- `base` debe estar entre `2` y `36` inclusive. Si no, lanza `IllegalArgumentException`.
- Usá dígitos `0-9` y letras mayúsculas `A-Z` para valores `10..35`.
- Ambos métodos deben soportar el signo negativo `'-'` al comienzo (sin `Integer.toString`/`parseInt` en `aBase`/`desdeBase`).
- `desdeBase`: ignora espacios alrededor del texto, acepta letras en minúscula o mayúscula, y si `texto == null`, está vacío, tiene solo `"-"`, contiene un carácter inválido para esa `base` o produce overflow de `int`, lanza `IllegalArgumentException`.
