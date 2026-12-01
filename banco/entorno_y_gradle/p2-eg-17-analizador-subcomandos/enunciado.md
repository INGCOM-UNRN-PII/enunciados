# Analizador de Subcomandos CLI

Implementá en el paquete `ar.unrn`:
1. Un `record ComandoCli(String subcomando, boolean verbose, String perfil, List<String> objetivos)` (o clase con los mismos getters `subcomando()`, `verbose()`, `perfil()`, `objetivos()`).
2. La clase `AnalizadorSubcomandos` con el método:
   - `public static ComandoCli analizar(String[] args)`

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class AnalizadorSubcomandos {
    + {static} analizar(String[]) : ComandoCli
  }
  class ComandoCli <<record>>
}
AnalizadorSubcomandos ..> ComandoCli
```

## Reglas
- El primer argumento debe ser un subcomando válido: `"build"`, `"test"` o `"run"`. Si `args == null`, está vacío o el subcomando no es válido, lanza `IllegalArgumentException`.
- Flags soportados en cualquier posición posterior al subcomando:
  - `--verbose` o `-v`: activa `verbose = true` (por defecto `false`).
  - `--profile=<valor>`: fija `perfil` (por defecto `"default"`). Si `<valor>` está vacío, lanza `IllegalArgumentException`.
- Cualquier otro argumento que empiece con `-` es un flag desconocido y debe lanzar `IllegalArgumentException`.
- Los argumentos restantes (sin `-`) se agregan en orden a `objetivos` (lista inmutable).
