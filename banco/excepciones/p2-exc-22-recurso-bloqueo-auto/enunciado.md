# Bloqueo automático con AutoCloseable y control de ciclo de vida

Implementá en el paquete `ar.unrn`:

1. `GestorBloqueos`:
   - `public boolean estaBloqueado(String recurso)`
   - `public SesionBloqueo adquirir(String recurso)`: si `recurso == null || recurso.isBlank()`, lanza `IllegalArgumentException`; si el recurso ya está bloqueado, lanza `IllegalStateException`. Caso contrario lo marca bloqueado y devuelve una `SesionBloqueo`.
2. `SesionBloqueo` (implementa `AutoCloseable`):
   - `public String operar(String comando)`: si la sesión ya fue cerrada, lanza `IllegalStateException`. Si `comando == null`, lanza `IllegalArgumentException`. Caso contrario devuelve `recurso + ":" + comando`.
   - `public boolean estaCerrada()`
   - `public void close()`: es idempotente y libera el recurso en `GestorBloqueos`.
