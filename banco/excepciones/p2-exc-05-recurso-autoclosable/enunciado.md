# Recurso AutoCloseable y try-with-resources

Implementá en el paquete `ar.unrn`:

1. `SesionRecurso implements AutoCloseable`:
   - `public String ejecutar(String comando)`: si está cerrada, lanzá `IllegalStateException`; si `comando` es `"FALLAR"`, lanzá `RuntimeException("Fallo simulado")`; si no, retorná `"OK:" + comando`.
   - `public void close()`: marca la sesión como cerrada (idempotente).
   - `public boolean estaCerrada()`.
2. `EjecutorSeguro`:
   - `public static String ejecutarYCerrar(SesionRecurso sesion, String comando)`: usa `try-with-resources` sobre `sesion` (si `sesion == null`, lanzá `IllegalArgumentException`) para ejecutar `comando` y garantizar que `sesion` quede cerrada incluso si `ejecutar` lanza excepción.
