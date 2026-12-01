# Conjetura de Goldbach

Implementá en el paquete `ar.unrn` la clase `ConjeturaGoldbach` con:
- `public static int[] descomponer(int par)`

## Reglas
- Todo número entero par mayor que `2` puede expresarse como la suma de dos números primos `p + q`.
- Si `par <= 2` o `par % 2 != 0`, lanza `IllegalArgumentException`.
- Retorna un arreglo `new int[]{p, q}` con `p <= q`, ambos primos y `p + q == par`, eligiendo el **menor** primo `p` posible (ej. `descomponer(10)` -> `{3, 7}`, `descomponer(4)` -> `{2, 2}`).
