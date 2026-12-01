# Generador de build.gradle Básico

Implementá en el paquete `ar.unrn` la clase `GeneradorBuildGradle` con:
- `public static boolean esCoordenadaValida(String coordenada)`
- `public static String generar(String group, String version, String mainClass, int javaVersion, List<String> dependencias)`

## Reglas
- `esCoordenadaValida(coordenada)`: debe tener exactamente 3 partes separadas por `:` (`group:artifact:version`), ninguna vacía ni con espacios.
- `generar`:
  - `group`, `version` y `mainClass` no pueden ser nulos ni estar en blanco.
  - `javaVersion` debe ser `>= 17`.
  - `dependencias` no puede ser nula y todas sus entradas deben cumplir `esCoordenadaValida`. Si alguna regla falla, lanza `IllegalArgumentException`.
  - Debe retornar un texto con las secciones `plugins { id 'application' }`, `group = '<group>'`, `version = '<version>'`, `java { toolchain { languageVersion = JavaLanguageVersion.of(<javaVersion>) } }`, `application { mainClass = '<mainClass>' }` y `dependencies { implementation '<dep>' ... }`.
