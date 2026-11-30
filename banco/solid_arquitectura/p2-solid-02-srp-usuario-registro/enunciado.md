# SRP — Validación, hash y notificación en registro de usuarios

Diseñá un flujo de registro de usuarios en `ar.unrn` separando las responsabilidades de validación, codificación de contraseña, persistencia y notificación.

## Componentes requeridos

1. `Usuario` (clase):
   - `Usuario(String email, String passwordHash, String nombre)`
   - Getters: `email()`, `passwordHash()`, `nombre()`.

2. `ValidadorUsuario` (clase):
   - `void validar(String email, String passwordPlana, String nombre)`:
     - `email` debe contener `@` y `.` después de `@`, sin espacios (`IllegalArgumentException`).
     - `passwordPlana` debe tener al menos 8 caracteres (`IllegalArgumentException`).
     - `nombre` no puede ser nulo ni estar en blanco (`IllegalArgumentException`).

3. `CodificadorPassword` (interfaz) y `CodificadorSha256` (implementación usando `java.security.MessageDigest` en hexadecimal minúscula):
   - `String codificar(String passwordPlana)`.

4. `NotificadorBienvenida` (interfaz):
   - `void enviarBienvenida(Usuario usuario)`.

5. `RepositorioUsuarios` (interfaz):
   - `boolean existeEmail(String email)`
   - `void guardar(Usuario usuario)`
   - `Optional<Usuario> buscarPorEmail(String email)`

6. `ServicioRegistro` (clase):
   - Constructor `ServicioRegistro(ValidadorUsuario validador, CodificadorPassword codificador, RepositorioUsuarios repositorio, NotificadorBienvenida notificador)`.
   - `Usuario registrar(String email, String passwordPlana, String nombre)`:
     - Valida los datos.
     - Si el email ya existe (case-insensitive o normalizado a minúsculas), lanza `IllegalStateException`.
     - Codifica la contraseña, crea el `Usuario` con el email normalizado (`trim().toLowerCase()`), lo guarda y envía la bienvenida.
