# Wildcards Acotados (PECS)

Implementá `EstadisticasNumericas` en `ar.unrn`:
- `static double sumar(List<? extends Number> numeros)`: suma todos los valores (`0.0` si está vacía).
- `static double promedio(List<? extends Number> numeros)`: si está vacía lanzá `IllegalArgumentException`.
- `static <T> void copiar(List<? extends T> origen, List<? super T> destino)`: copia todos los elementos de `origen` al final de `destino`.
