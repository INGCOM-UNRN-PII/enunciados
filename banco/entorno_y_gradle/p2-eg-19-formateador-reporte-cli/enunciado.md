# Formateador de Reporte CLI

Implementá en el paquete `ar.unrn` la clase `FormateadorReporteCli` con:
- `public static String barraProgreso(int completadas, int total, int ancho)`
- `public static String formatearDuracion(long milisegundos)`

## Reglas
- `barraProgreso`:
  - `total > 0`, `0 <= completadas <= total`, `ancho >= 1`. Si no se cumple, lanza `IllegalArgumentException`.
  - Calcula `llenos = (completadas * ancho) / total` (división entera) y `porcentaje = (completadas * 100) / total`.
  - Formato exacto: `[####------] 40%` (usando `#` para completado y `-` para restante).
- `formatearDuracion`:
  - Si `milisegundos < 0`, lanza `IllegalArgumentException`.
  - Si `milisegundos < 1000`, retorna `"<ms>ms"` (ej. `"450ms"`).
  - Si `1000 <= milisegundos < 60000`, retorna segundos con 1 decimal usando punto decimal: `"1.5s"` (redondeo/formato con `Locale.ROOT` `%.1fs`).
  - Si `milisegundos >= 60000`, retorna `"<min>m <seg>s"` con segundos enteros redondeados hacia abajo (ej. `125000` -> `"2m 5s"`).
