# Serialización y deserialización de mapa plano en JSON

Implementá en el paquete `ar.unrn` la clase `JsonPlanoCodec` sin usar librerías externas, capaz de serializar y deserializar objetos JSON planos `Map<String, String>` (por ejemplo `{"host":"localhost","ruta":"C:\\app"}`).

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class JsonPlanoCodec {
    + serializar(Map<String, String>) : String
    + deserializar(String) : Map<String, String>
    + guardar(Path, Map<String, String>) : void
    + cargar(Path) : Map<String, String>
  }
}
```

## Requisitos

- `public String serializar(Map<String, String> mapa)`: escapa `\`, `"` y `
`.
- `public Map<String, String> deserializar(String json)`: parsea un objeto JSON `{ "k": "v", ... }` soportando espacios en blanco y escapes `"`, `\`, `
`. Lanza `IllegalArgumentException` si la sintaxis es inválida.
- `public void guardar(Path archivo, Map<String, String> mapa)`
- `public Map<String, String> cargar(Path archivo)`: si no existe, devuelve mapa vacío.
