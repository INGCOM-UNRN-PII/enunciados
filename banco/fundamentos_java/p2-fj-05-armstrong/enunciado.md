# Números Narcisistas (Armstrong)

Implementá en el paquete `ar.unrn` la clase `NumerosArmstrong` con:
- `public static boolean esArmstrong(int n)`
- `public static int contarEnRango(int desde, int hasta)`

## Reglas
- Un número `n >= 0` de `d` dígitos es Armstrong si la suma de cada uno de sus dígitos elevado a `d` es igual a `n` (ej. `153 = 1^3 + 5^3 + 3^3`, `0` y `1`..`9` también lo son).
- Si `n < 0`, `esArmstrong` lanza `IllegalArgumentException`.
- `contarEnRango(desde, hasta)` cuenta cuántos números Armstrong hay en `[desde, hasta]` inclusive. Si `desde < 0` o `desde > hasta`, lanza `IllegalArgumentException`.
