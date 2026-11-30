# Validador de paquetes Java y ruta de directorios

Implementá en el paquete `ar.unrn` la clase `ValidadorPaquete` con:

- `public static boolean esPaqueteValido(String nombrePaquete)`
- `public static String rutaRelativa(String nombrePaquete)`

## Reglas
- `esPaqueteValido`:
  - Retorna `false` si es `null` o vacío.
  - No debe empezar ni terminar con `.`, ni tener `..`.
  - Cada segmento separado por `.` debe empezar con letra minúscula `[a-z]` o `_`, y continuar solo con `[a-z0-9_]`.
  - Ningún segmento puede ser una palabra reservada (`class`, `int`, `public`, `static`, `void`, `return`, `package`, `import`).
- `rutaRelativa`:
  - Si el paquete no es válido, lanzá `IllegalArgumentException`.
  - Si es válido, retorná los segmentos separados por `/` (ej: `"ar.unrn.tp1"` -> `"ar/unrn/tp1"`).
