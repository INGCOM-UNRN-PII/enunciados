# Subarreglo de Suma Máxima (Kadane)

Implementá en el paquete `ar.unrn` la clase `Kadane` con:
- `public static int sumaMaximaSubarreglo(int[] datos)`
- `public static int[] rangoSumaMaxima(int[] datos)`

## Reglas
- `datos` no puede ser `null` ni vacío (si lo es, lanza `IllegalArgumentException`).
- El subarreglo debe contener al menos **un** elemento (incluso si todos son negativos).
- `rangoSumaMaxima` retorna `new int[]{inicio, fin, suma}` con los índices inclusivos `inicio <= fin` y la `suma` máxima. Ante empates, preferí el subarreglo que comienza antes (y si coincide inicio, el más corto).
