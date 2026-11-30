# Coordenada de artefacto Gradle

Implementá en el paquete `ar.unrn` la clase inmutable `CoordenadaGradle` con:

- Constructor `public CoordenadaGradle(String group, String artifact, String version)`
- Getters: `group()`, `artifact()`, `version()`
- Método `public String comoNotacion()` que retorna `"<group>:<artifact>:<version>"`.
- Método estático `public static CoordenadaGradle parsear(String notacion)`

## Reglas
- Ninguno de los tres componentes puede ser `null` ni estar en blanco (se guardan sin espacios extremos). Si alguno es inválido, lanzá `IllegalArgumentException`.
- `parsear`: recibe `"group:artifact:version"`. Si `notacion` es `null` o no tiene exactamente 3 partes separadas por `:`, lanzá `IllegalArgumentException`.
