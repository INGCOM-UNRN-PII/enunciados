# Números Felices

Implementá en el paquete `ar.unrn` la clase `NumerosFelices` con:
- `public static boolean esFeliz(int n)`
- `public static int siguienteFeliz(int desde)`

## Reglas
- Un número entero positivo es feliz si al reemplazarlo repetidamente por la suma de los cuadrados de sus dígitos se llega a `1`. Si entra en un ciclo sin llegar a `1`, no es feliz.
- Si `n <= 0` o `desde <= 0`, ambos métodos lanzan `IllegalArgumentException`.
- `siguienteFeliz(desde)` retorna el menor número feliz `>= desde`.
