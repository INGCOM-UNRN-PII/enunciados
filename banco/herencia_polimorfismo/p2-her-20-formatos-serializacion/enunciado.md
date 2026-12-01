# Serializadores Polimórficos de Registros

Implementá la interfaz `SerializadorRegistro`, tres formatos concretos y `ExportadorDatos` en `ar.unrn`.

## Requisitos
- Interfaz `SerializadorRegistro`:
  - `String serializar(Map<String, String> datos);` (`datos != null`, si no `IllegalArgumentException`).
  - Las claves deben procesarse en **orden alfabético** (`TreeMap` o `sorted()`) para garantizar salida determinística.
- Implementaciones:
  - `SerializadorCsv`: valores ordenados por clave separados por `","` (ej. `"Ana,30"`). Si el mapa está vacío, retorna `""`.
  - `SerializadorKeyValue`: líneas `"clave=valor"` separadas por `"
"` (sin `
` final).
  - `SerializadorJsonSimple`: formato `"{"k1":"v1","k2":"v2"}"` (sin espacios extra; si vacío, `"{}"`).
- `ExportadorDatos(SerializadorRegistro serializador)`:
  - `serializador != null` (`IllegalArgumentException`).
  - `String exportarTodos(List<Map<String, String>> registros)`: serializa cada registro y los une con `"
"`.
