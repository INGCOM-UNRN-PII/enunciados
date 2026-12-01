# Validador de Versiones SemVer

Implementá en el paquete `ar.unrn` la clase `ValidadorSemver` con los siguientes métodos estáticos:

- `public static boolean esValida(String version)`
- `public static int comparar(String v1, String v2)`
- `public static boolean esCompatible(String requerida, String actual)`

## Reglas
- Una versión SemVer válida tiene el formato `MAJOR.MINOR.PATCH` donde cada componente es un entero no negativo sin ceros a la izquierda (salvo el `0` mismo), opcionalmente seguido de `-pre` (donde `pre` es alfanumérico, puntos o guiones, no vacío).
- `esValida(null)` retorna `false`.
- `comparar(v1, v2)` compara primero `MAJOR`, luego `MINOR`, luego `PATCH`. Si coinciden los tres: una versión sin `-pre` es mayor que una con `-pre`; si ambas tienen `-pre`, se comparan lexicográficamente. Si alguna es inválida o `null`, lanza `IllegalArgumentException`.
- `esCompatible(requerida, actual)` retorna `true` si `actual >= requerida` y comparten compatibilidad: si `MAJOR > 0`, deben tener el mismo `MAJOR`; si `MAJOR == 0`, deben coincidir `MAJOR` y `MINOR`. Si alguna es inválida, lanza `IllegalArgumentException`.
