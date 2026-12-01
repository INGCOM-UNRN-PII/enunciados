# Null Object — Logger silencioso sin chequeos null

Implementá el patrón **Null Object** en `ar.unrn` para evitar comprobaciones `if (logger != null)` en un procesador de tareas.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  interface LoggerSistema {
    + info(String) : void
    + error(String) : void
  }
  class LoggerMemoria {
    + info(String) : void
    + error(String) : void
    + registros() : List<String>
  }
  class LoggerNulo {
    + info(String) : void
    + error(String) : void
  }
  class ProcesadorTareas {
    + <<create>> ProcesadorTareas(LoggerSistema)
    + ejecutarLote(List<String>) : int
  }
}
LoggerSistema <|.. LoggerMemoria
LoggerSistema <|.. LoggerNulo
ProcesadorTareas ..> LoggerSistema
```

## Especificación

1. `LoggerSistema` (interfaz): `void info(String mensaje)` y `void error(String mensaje)`.
2. `LoggerMemoria` (implementa `LoggerSistema`): guarda mensajes con prefijo `"INFO: "` / `"ERROR: "` y expone `List<String> registros()`.
3. `LoggerNulo` (implementa `LoggerSistema`): no hace nada (no-op).
4. `ProcesadorTareas`:
   - Constructor `ProcesadorTareas(LoggerSistema logger)`: si `logger == null`, usa `new LoggerNulo()` internamente.
   - `int ejecutarLote(List<String> tareas)`: procesa cada tarea no blanca registrando `info("OK:" + t)` y devolviendo la cantidad de tareas exitosas; si alguna tarea es nula o en blanco registra `error("INVALIDA")` y la omite.
