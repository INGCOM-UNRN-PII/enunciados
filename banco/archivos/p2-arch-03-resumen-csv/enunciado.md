# Procesador de ventas CSV

Implementá en el paquete `ar.unrn` la clase `ProcesadorVentasCsv` con:

- `public static double calcularTotal(Path archivoCsv) throws IOException`
- `public static void escribirResumen(Path origenCsv, Path destinoTxt) throws IOException`

## Formato de entrada
- Primera línea: encabezado `producto,cantidad,precioUnitario` (se ignora).
- Filas siguientes (ignorando líneas en blanco): `<producto>,<entero>,<double>`.
- Si una fila no tiene 3 columnas o los números son inválidos, lanzá `IllegalArgumentException`.

## Reglas
- `calcularTotal`: suma `cantidad * precioUnitario` de todas las filas.
- `escribirResumen`: agrupa el total vendido por `producto` (en orden alfabético de producto) y escribe líneas `"<producto>: <total>"` formateado con 2 decimales (`Locale.US`) en `destinoTxt` (UTF-8).
