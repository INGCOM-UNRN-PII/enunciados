# Cifrado de Vigenère

Implementá en el paquete `ar.unrn` la clase `CifradoVigenere` con:
- `public static String cifrar(String texto, String clave)`
- `public static String descifrar(String texto, String clave)`

## Reglas
- `texto` no puede ser `null`. `clave` no puede ser `null`, vacía ni contener caracteres fuera de `A-Z`/`a-z`. Si no cumple, lanza `IllegalArgumentException`.
- Solo se cifran/descifran las letras ASCII `A-Z` y `a-z`, preservando su mayúscula/minúscula original.
- Cualquier otro carácter (espacios, números, signos) se deja intacto **sin consumir** una posición de la clave.
