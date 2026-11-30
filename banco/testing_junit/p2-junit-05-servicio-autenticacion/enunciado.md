# Servicio de Autenticación con Bloqueo Temporal

Implementá `ServicioAutenticacion` en `ar.unrn` usando las interfaces `RepositorioUsuarios` y `Reloj` (para controlar el tiempo sin `Thread.sleep`).

## Reglas
- `RepositorioUsuarios`: `Optional<String> claveDe(String usuario);`
- `Reloj`: `Instant ahora();`
- `ServicioAutenticacion(RepositorioUsuarios repo, Reloj reloj)`:
  - `boolean autenticar(String usuario, String clave)`:
    - Si el usuario está bloqueado (`reloj.ahora().isBefore(bloqueadoHasta)`), lanzá `UsuarioBloqueadoException`.
    - Si las credenciales coinciden, reiniciá los intentos fallidos de ese usuario y devolvé `true`.
    - Si el usuario no existe o la clave no coincide, incrementá sus intentos fallidos y devolvé `false`. Al llegar al 3er intento fallido consecutivo, bloquealo por 15 minutos desde `reloj.ahora()`.
