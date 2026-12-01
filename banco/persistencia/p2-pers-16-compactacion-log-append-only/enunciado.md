# Log append-only con compactación de sobrescrituras y tombstones

Implementá en `ar.unrn` un almacén clave-valor basado en un log append-only (`SET|clave|valor` y `DEL|clave`) con operación de compactación que reescriba el archivo conservando únicamente el estado vigente.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class AlmacenLogCompactable {
    + <<create>> AlmacenLogCompactable(Path)
    + put(String, String) : void
    + delete(String) : void
    + get(String) : Optional<String>
    + compactar() : int
  }
}
```

## Especificación

1. `AlmacenLogCompactable`:
   - Constructor `AlmacenLogCompactable(Path archivoLog)`: reconstruye el estado en memoria leyendo el log si existe.
   - `void put(String clave, String valor)`: agrega línea `SET|clave|valor` al final del archivo y actualiza el mapa en memoria. (Validar clave y valor sin `|` ni saltos de línea, clave no blanca).
   - `void delete(String clave)`: agrega línea `DEL|clave` al archivo y elimina la clave de memoria.
   - `Optional<String> get(String clave)`.
   - `int compactar()`: reescribe el archivo únicamente con las entradas `SET|clave|valor` vigentes (eliminando sobrescrituras previas y tombstones `DEL`), y devuelve la cantidad de líneas que tenía el archivo antes de compactar menos las actuales (líneas ahorradas).
