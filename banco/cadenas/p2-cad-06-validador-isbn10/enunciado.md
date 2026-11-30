# Validador de código ISBN-10

Implementá en el paquete `ar.unrn` la clase `ValidadorIsbn` con:

- `public static boolean esIsbn10Valido(String isbn)`

## Reglas
- Si `isbn` es `null`, retorná `false`.
- Quitá guiones `'-'` y espacios en blanco.
- Debe quedar una cadena de exactamente 10 caracteres:
  - Los primeros 9 deben ser dígitos `'0'..'9'`.
  - El décimo puede ser un dígito `'0'..'9'` o `'X'`/`'x'` (que vale `10`).
- Calculá `suma = 10*d1 + 9*d2 + ... + 1*d10`. Es válido si y solo si `suma % 11 == 0`.
