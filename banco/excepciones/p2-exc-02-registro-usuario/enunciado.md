# Validación de registro de usuario con excepción detallada

Implementá en el paquete `ar.unrn`:

1. `UsuarioInvalidoException` (checked, hereda de `Exception`) con campo `campo` (`String`) y getter `campo()`.
2. `ValidadorUsuario` con:
   - `public static void validarNombre(String nombre) throws UsuarioInvalidoException` (no `null`, no en blanco, mínimo 3 caracteres sin espacios extremos; si falla, `campo = "nombre"`).
   - `public static void validarEdad(int edad) throws UsuarioInvalidoException` (entre `18` y `120` inclusive; si falla, `campo = "edad"`).
   - `public static void validarEmail(String email) throws UsuarioInvalidoException` (no `null`, contiene `'@'` con parte previa y posterior no vacías y un `'.'` en el dominio; si falla, `campo = "email"`).
   - `public static void registrar(String nombre, int edad, String email) throws UsuarioInvalidoException` que ejecuta las tres validaciones en orden.
