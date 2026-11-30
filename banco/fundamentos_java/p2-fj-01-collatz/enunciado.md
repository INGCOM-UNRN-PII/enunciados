# Secuencia de Collatz

Implementá en el paquete `ar.unrn` la clase `Collatz` con los métodos estáticos:

- `public static int pasosHastaUno(int n)`
- `public static long maximoEnSecuencia(int n)`

## Reglas
- Si `n <= 0`, ambos métodos deben lanzar `IllegalArgumentException`.
- Regla de Collatz: si el número actual es par, se divide por `2`; si es impar, se reemplaza por `3 * actual + 1` (usá `long` internamente para evitar overflow).
- `pasosHastaUno(1)` retorna `0`.
- `maximoEnSecuencia(n)` incluye al propio `n` y retorna el mayor valor alcanzado hasta llegar a `1`.
