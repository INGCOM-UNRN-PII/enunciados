# Distancia de Hamming y Levenshtein

Implementá en el paquete `ar.unrn` la clase `DistanciaEdicion` con:
- `public static int distanciaHamming(String a, String b)`
- `public static int distanciaLevenshtein(String a, String b)`

## Reglas
- Ambos métodos lanzan `IllegalArgumentException` si `a == null` o `b == null`.
- `distanciaHamming(a, b)`: requiere `a.length() == b.length()` (si difieren, lanza `IllegalArgumentException`). Retorna la cantidad de posiciones donde los caracteres difieren.
- `distanciaLevenshtein(a, b)`: retorna el mínimo número de operaciones (inserción, eliminación o sustitución de 1 carácter) para transformar `a` en `b`.
