# Coordenada de artefacto Gradle

Implementá en el paquete `ar.unrn` la clase inmutable `CoordenadaGradle` con:

- Constructor `public CoordenadaGradle(String group, String artifact, String version)`
- Getters: `group()`, `artifact()`, `version()`
- Método `public String comoNotacion()` que retorna `"<group>:<artifact>:<version>"`.
- Método estático `public static CoordenadaGradle parsear(String notacion)`

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class CoordenadaGradle {
    + <<create>> CoordenadaGradle(String, String, String)
    + group() : String
    + artifact() : String
    + version() : String
    + comoNotacion() : String
    + {static} parsear(String) : CoordenadaGradle
  }
}
```

## Reglas
- Ninguno de los tres componentes puede ser `null` ni estar en blanco (se guardan sin espacios extremos). Si alguno es inválido, lanzá `IllegalArgumentException`.
- `parsear`: recibe `"group:artifact:version"`. Si `notacion` es `null` o no tiene exactamente 3 partes separadas por `:`, lanzá `IllegalArgumentException`.
