# Null Object — Logger silencioso sin chequeos null

Implementá el patrón **Null Object** en `ar.unrn` para evitar comprobaciones `if (logger != null)` en un procesador de tareas.

## Especificación

1. `LoggerSistema` (interfaz): `void info(String mensaje)` y `void error(String mensaje)`.
2. `LoggerMemoria` (implementa `LoggerSistema`): guarda mensajes con prefijo `"INFO: "` / `"ERROR: "` y expone `List<String> registros()`.
3. `LoggerNulo` (implementa `LoggerSistema`): no hace nada (no-op).
4. `ProcesadorTareas`:
   - Constructor `ProcesadorTareas(LoggerSistema logger)`: si `logger == null`, usa `new LoggerNulo()` internamente.
   - `int ejecutarLote(List<String> tareas)`: procesa cada tarea no blanca registrando `info("OK:" + t)` y devolviendo la cantidad de tareas exitosas; si alguna tarea es nula o en blanco registra `error("INVALIDA")` y la omite.
