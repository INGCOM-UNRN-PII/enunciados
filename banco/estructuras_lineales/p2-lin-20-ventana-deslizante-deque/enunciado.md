# Máximo en ventana deslizante con Deque

Implementá en el paquete `ar.unrn` la clase `VentanaDeslizante` con el método estático:

- `public static int[] maximosEnVentana(int[] datos, int k)`

Dado un arreglo `datos` de longitud `n` y un tamaño de ventana `k`, debe devolver un arreglo de longitud `n - k + 1` donde la posición `i` contiene el máximo del subarreglo `datos[i .. i + k - 1]`.

## Requisitos y complejidad

- Si `datos == null`, `k <= 0` o `k > datos.length` (cuando `datos.length > 0`), lanza `IllegalArgumentException`. Si `datos.length == 0`, devuelve `new int[0]` siempre que `k > 0`.
- Debe ejecutarse en tiempo **O(n)** utilizando una `Deque<Integer>` monótona decreciente de índices.
