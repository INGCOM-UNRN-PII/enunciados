# Formateador de duración de ejecución

Implementá en el paquete `ar.unrn` la clase `CronometroFormato` con:

- `public static String formatearDuracionMs(long milisegundos)`

## Reglas
- Si `milisegundos < 0`, lanzá `IllegalArgumentException`.
- Si `milisegundos < 1000`, retorná `"<milisegundos>ms"` (ej: `"450ms"`).
- Si `1000 <= milisegundos < 60000`, retorná segundos con 2 decimales usando punto decimal (`Locale.US`), seguido de `"s"` (ej: `1500` -> `"1.50s"`).
- Si `milisegundos >= 60000`, retorná `"<min>m <seg>s"` con segundos enteros truncados (ej: `65000` -> `"1m 5s"`).
