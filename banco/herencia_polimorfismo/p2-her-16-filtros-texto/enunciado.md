# Pipeline de Filtros de Texto

Implementá la interfaz `FiltroTexto`, cuatro filtros concretos y `PipelineTexto` en `ar.unrn`.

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
