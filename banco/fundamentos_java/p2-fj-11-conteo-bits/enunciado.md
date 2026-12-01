# Operaciones con Bits

Implementá en el paquete `ar.unrn` la clase `OperacionesBits` con:
- `public static int contarBitsEnUno(int n)`
- `public static boolean esPotenciaDeDos(int n)`
- `public static int distanciaHamming(int a, int b)`

## Reglas
- `contarBitsEnUno(n)` cuenta los bits en `1` de la representación de 32 bits en complemento a dos (ej. `contarBitsEnUno(-1) == 32`).
- `esPotenciaDeDos(n)` retorna `true` si `n > 0` y tiene exactamente un bit en `1`.
- `distanciaHamming(a, b)` retorna la cantidad de posiciones de bit en las que difieren `a` y `b`.
