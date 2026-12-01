# Ventana Deslizante Máxima

Implementá en el paquete `ar.unrn` la clase `VentanaDeslizante` con:
- `public static int[] maximoPorVentana(int[] datos, int k)`
- `public static int sumaMaximaVentana(int[] datos, int k)`

## Reglas
- `datos` no puede ser `null` ni vacío, y `1 <= k <= datos.length`. Si no se cumple, lanza `IllegalArgumentException`.
- `maximoPorVentana(datos, k)` retorna un arreglo de longitud `datos.length - k + 1` donde la posición `i` es el máximo de `datos[i .. i + k - 1]`.
- `sumaMaximaVentana(datos, k)` retorna la mayor suma posible entre todos los subarreglos contiguos de longitud `k` (en $O(n)$).
