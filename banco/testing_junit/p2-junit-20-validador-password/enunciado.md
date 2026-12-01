# Validador de contraseñas con tests parametrizados

Implementá `ValidadorPassword` en `ar.unrn`:

- `public boolean esSegura(String password)`:
  - Devuelve `false` si `password == null`.
  - Debe tener longitud `>= 8`.
  - No debe contener espacios en blanco (`Character.isWhitespace`).
  - Debe contener al menos: 1 letra mayúscula, 1 letra minúscula, 1 dígito y 1 carácter especial (no letra ni dígito).
- Verificá con `@ParameterizedTest` (`@ValueSource` y `@NullSource` / `@CsvSource`) contraseñas válidas e inválidas por cada regla.
