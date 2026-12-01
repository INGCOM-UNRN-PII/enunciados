# Filtro de Logs de Consola

Implementá en el paquete `ar.unrn` la clase `FiltroLogsGradle` con:
- `public enum Nivel { DEBUG, INFO, WARN, ERROR }`
- `public static List<String> filtrar(List<String> lineas, Nivel minimo)`
- `public static List<String> erroresUnicos(List<String> lineas)`

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class FiltroLogsGradle {
    + {static} filtrar(List<String>, Nivel) : List<String>
    + {static} erroresUnicos(List<String>) : List<String>
  }
  enum Nivel {
    DEBUG
    INFO
    WARN
    ERROR
  }
}
FiltroLogsGradle ..> Nivel
```

## Reglas
- Cada línea con prefijo `[DEBUG] `, `[INFO] `, `[WARN] ` o `[ERROR] ` pertenece a ese nivel. Las líneas que no comienzan con un prefijo válido se ignoran.
- `filtrar(lineas, minimo)` retorna una lista inmutable con las líneas cuyo nivel sea `>= minimo` (según el orden `DEBUG < INFO < WARN < ERROR`), preservando el orden original.
- `erroresUnicos(lineas)` retorna los mensajes (sin el prefijo `"[ERROR] "`) de las líneas de error, sin duplicados y manteniendo el orden de primera aparición.
- Si `lineas == null` o `minimo == null`, lanza `IllegalArgumentException`.
