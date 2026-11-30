# Registro incremental (append) y lectura de últimas líneas

Implementá en el paquete `ar.unrn` la clase `LoggerArchivo` con:

- `public static void registrar(Path archivo, String mensaje) throws IOException`
- `public static List<String> leerUltimas(Path archivo, int n) throws IOException`

## Reglas
- `registrar`: si `archivo == null` o `mensaje == null`, lanzá `IllegalArgumentException`. Agrega `mensaje` como nueva línea al final del archivo (creándolo si no existe, usando `StandardOpenOption.CREATE, StandardOpenOption.APPEND` en UTF-8).
- `leerUltimas`: si `archivo == null` o `n < 0`, lanzá `IllegalArgumentException`. Si el archivo no existe, retorna `List.of()`. Si `n == 0`, retorna `List.of()`. Caso contrario, retorna hasta las últimas `n` líneas en orden cronológico.
