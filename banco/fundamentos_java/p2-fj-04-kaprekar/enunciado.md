# Constante y Números de Kaprekar

Implementá en el paquete `ar.unrn` la clase `Kaprekar` con:
- `public static int pasosKaprekar(int n)`
- `public static boolean esNumeroKaprekar(int n)`

## Reglas
- `pasosKaprekar(n)`:
  - `n` debe estar entre `1000` y `9999` (4 dígitos), o bien tener hasta 4 dígitos rellenando con ceros a la izquierda? Especificación estricta: `1 <= n <= 9998` con al menos dos dígitos distintos al representarlo en 4 dígitos (ej. `1111` o `0000` son inválidos). Si no cumple, lanza `IllegalArgumentException`.
  - En cada paso, ordená los 4 dígitos en orden descendente y ascendente, y restá `mayor - menor`. Retorná la cantidad de pasos hasta alcanzar `6174` (`pasosKaprekar(6174)` es `0`).
- `esNumeroKaprekar(n)`:
  - Para `n >= 1` (`n <= 0` lanza `IllegalArgumentException`), calculá `cuadrado = (long) n * n`. Es Kaprekar si existe alguna partición decimal del cuadrado en dos partes `izq` y `der` (con `der > 0`) tal que `izq + der == n` (ej. `45^2 = 2025`, `20 + 25 = 45`; `1` también es Kaprekar tomando `izq = 0, der = 1`).
