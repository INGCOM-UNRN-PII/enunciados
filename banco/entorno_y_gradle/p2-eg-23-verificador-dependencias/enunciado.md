# Verificador de Conflictos de Dependencias

Implementá en el paquete `ar.unrn` la clase `VerificadorDependencias` con:
- `public static Map<String, String> resolverConflictos(List<String> coordenadas)`
- `public static Set<String> modulosEnConflicto(List<String> coordenadas)`

## Reglas
- Cada entrada tiene formato `group:artifact:version` donde `version` es `MAJOR.MINOR.PATCH` (números enteros no negativos). Si `coordenadas == null` o alguna entrada es inválida, lanza `IllegalArgumentException`.
- La clave del módulo es `group:artifact`.
- `resolverConflictos`: retorna un mapa `group:artifact -> versionMaxima` eligiendo la mayor versión SemVer numérica (`MAJOR`, luego `MINOR`, luego `PATCH`).
- `modulosEnConflicto`: retorna el conjunto de `group:artifact` que aparecen con más de una versión distinta en la lista.
