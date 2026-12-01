# Filtro de Logs de Consola

Implementá en el paquete `ar.unrn` la clase `FiltroLogsGradle` con:
- `public enum Nivel { DEBUG, INFO, WARN, ERROR }`
- `public static List<String> filtrar(List<String> lineas, Nivel minimo)`
- `public static List<String> erroresUnicos(List<String> lineas)`

## Reglas
- Cada línea con prefijo `[DEBUG] `, `[INFO] `, `[WARN] ` o `[ERROR] ` pertenece a ese nivel. Las líneas que no comienzan con un prefijo válido se ignoran.
- `filtrar(lineas, minimo)` retorna una lista inmutable con las líneas cuyo nivel sea `>= minimo` (según el orden `DEBUG < INFO < WARN < ERROR`), preservando el orden original.
- `erroresUnicos(lineas)` retorna los mensajes (sin el prefijo `"[ERROR] "`) de las líneas de error, sin duplicados y manteniendo el orden de primera aparición.
- Si `lineas == null` o `minimo == null`, lanza `IllegalArgumentException`.
