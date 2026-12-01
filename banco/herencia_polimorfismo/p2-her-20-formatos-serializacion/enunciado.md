# Serializadores Polimórficos de Registros

Implementá la interfaz `SerializadorRegistro`, tres formatos concretos y `ExportadorDatos` en `ar.unrn`.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  interface SerializadorRegistro {
    + serializar(Map<String, String>) : String
  }
  class ExportadorDatos {
    + <<create>> ExportadorDatos(SerializadorRegistro)
    + exportarTodos(List<Map<String, String>>) : String
  }
  class SerializadorCsv {
    + serializar(Map<String, String>) : String
  }
  class SerializadorJsonSimple {
    + serializar(Map<String, String>) : String
  }
  class SerializadorKeyValue {
    + serializar(Map<String, String>) : String
  }
}
SerializadorRegistro <|.. SerializadorCsv
SerializadorRegistro <|.. SerializadorJsonSimple
SerializadorRegistro <|.. SerializadorKeyValue
ExportadorDatos ..> SerializadorRegistro
```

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
