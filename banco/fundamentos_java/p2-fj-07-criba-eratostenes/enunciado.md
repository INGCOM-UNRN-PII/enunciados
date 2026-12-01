# Criba de Eratóstenes

Implementá en el paquete `ar.unrn` la clase `CribaEratostenes` con:
- `public static int[] primosHasta(int n)`
- `public static int cantidadPrimosHasta(int n)`

## Reglas
- Si `n < 0`, ambos métodos lanzan `IllegalArgumentException`.
- Para `n < 2`, `primosHasta` retorna un arreglo vacío `new int[0]` y `cantidadPrimosHasta` retorna `0`.
- Debe implementarse usando el algoritmo de la Criba de Eratóstenes con arreglo booleano de marcados hasta `n` inclusive.
