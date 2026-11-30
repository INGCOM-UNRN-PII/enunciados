# Verificador de versión del JDK

Implementá en el paquete `ar.unrn` la clase `VerificadorJdk` con los métodos estáticos:

- `public static int extraerVersionMayor(String javaVersion)`
- `public static boolean cumpleMinimo(String javaVersion, int minimoRequerido)`

## Reglas
- `extraerVersionMayor`:
  - Si `javaVersion` es `null` o está en blanco, lanzá `IllegalArgumentException`.
  - Si comienza con `"1."` (formato clásico como `"1.8.0_402"`), la versión mayor es el segundo componente (`8`).
  - En formato moderno (`"17"`, `"21.0.3"`, `"24.0.1-ea"`), la versión mayor es el primer número entero antes de `.` o `-`.
  - Si no se puede parsear un entero positivo, lanzá `IllegalArgumentException`.
- `cumpleMinimo`:
  - Si `minimoRequerido <= 0`, lanzá `IllegalArgumentException`.
  - Retorna `true` si la versión mayor extraída es `>= minimoRequerido`.
