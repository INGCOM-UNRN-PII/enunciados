# Pipeline de Filtros de Texto

Implementá la interfaz `FiltroTexto`, cuatro filtros concretos y `PipelineTexto` en `ar.unrn`.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  interface FiltroTexto {
    + aplicar(String) : String
  }
  class AMayusculas {
    + aplicar(String) : String
  }
  class EliminarDigitos {
    + aplicar(String) : String
  }
  class PipelineTexto {
    + <<create>> PipelineTexto(List<FiltroTexto>)
    + procesar(String) : String
  }
  class RecortarEspacios {
    + aplicar(String) : String
  }
  class ReemplazarTexto {
    + <<create>> ReemplazarTexto(String, String)
    + aplicar(String) : String
  }
}
FiltroTexto <|.. AMayusculas
FiltroTexto <|.. EliminarDigitos
FiltroTexto <|.. RecortarEspacios
FiltroTexto <|.. ReemplazarTexto
PipelineTexto ..> FiltroTexto
```

## Requisitos
- Interfaz `FiltroTexto`:
  - `String aplicar(String texto);` (si `texto == null`, lanzá `IllegalArgumentException`).
- Implementaciones:
  - `RecortarEspacios`: aplica `trim()` y colapsa múltiples espacios internos a uno solo (`"  a   b "` -> `"a b"`).
  - `AMayusculas`: convierte a mayúsculas.
  - `EliminarDigitos`: remueve todos los dígitos `0..9`.
  - `ReemplazarTexto(String buscar, String reemplazo)`: `buscar` no nulo ni vacío, `reemplazo != null` (`IllegalArgumentException`). Reemplaza todas las ocurrencias literales (`String.replace`).
- `PipelineTexto(List<FiltroTexto> filtros)`:
  - `filtros != null`, sin elementos nulos.
  - `String procesar(String entrada)`: `entrada != null` (`IllegalArgumentException`). Aplica cada filtro en orden secuencial.
