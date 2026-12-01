# Lector Tipado de Propiedades

Implementá en el paquete `ar.unrn` la clase `LectorPropiedades` con:
- Constructor `public LectorPropiedades(Path archivo)` que carga las propiedades en UTF-8 (si `archivo == null` o falla la lectura lanzando `IllegalArgumentException` o `UncheckedIOException`? Especificación: si `archivo == null` lanza `IllegalArgumentException`; si el archivo no existe o no se puede leer, lanza `UncheckedIOException`).
- `public String texto(String clave, String defecto)`
- `public int entero(String clave, int defecto)`
- `public boolean booleano(String clave, boolean defecto)`

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class LectorPropiedades {
    + <<create>> LectorPropiedades(Path)
    + texto(String, String) : String
    + entero(String, int) : int
    + booleano(String, boolean) : boolean
  }
}
```

## Reglas
- Si `clave` es `null` o en blanco, los métodos de consulta lanzan `IllegalArgumentException`.
- Si la clave no existe, devuelven `defecto`.
- `entero`: si el valor existe pero no es un entero válido, lanza `IllegalArgumentException`.
- `booleano`: solo acepta `"true"` o `"false"` (ignorando mayúsculas/minúsculas y espacios alrededor); ante cualquier otro valor lanza `IllegalArgumentException`.
