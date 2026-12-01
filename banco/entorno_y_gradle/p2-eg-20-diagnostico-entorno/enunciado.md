# Diagnóstico de Variables de Entorno

Implementá en el paquete `ar.unrn` la clase `DiagnosticoEntorno` con:
- `public static List<String> diagnosticar(Map<String, String> env)`
- `public static int extraerXmxEnMb(String javaOpts)`

## Reglas
- `diagnosticar(env)`: si `env == null`, lanza `IllegalArgumentException`. Devuelve una lista inmutable con los códigos de advertencia detectados (en el orden indicado):
  1. `"FALTA_JAVA_HOME"` si `JAVA_HOME` falta o está en blanco.
  2. `"FALTA_GRADLE_USER_HOME"` si `GRADLE_USER_HOME` falta o está en blanco.
  3. `"XMX_BAJO"` si `JAVA_OPTS` está presente y define `-Xmx` menor a `512` MB (si `JAVA_OPTS` no define `-Xmx`, no agrega esta advertencia; si tiene formato inválido de `-Xmx`, agrega `"XMX_INVALIDO"`).
- `extraerXmxEnMb(javaOpts)`:
  - Busca el token `-Xmx<n><unidad>` donde `<unidad>` puede ser `m`/`M` (MB) o `g`/`G` (GB -> multiplicar por 1024).
  - Si `javaOpts == null` o no contiene `-Xmx`, retorna `-1`.
  - Si contiene `-Xmx` con formato inválido (ej. `-Xmxabc` o número <= 0), lanza `IllegalArgumentException`.
