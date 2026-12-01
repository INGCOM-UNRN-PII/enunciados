# Objeto Valor Inmutable `Email`

Implementá la clase inmutable `Email` en `ar.unrn` que valide y normalice direcciones de correo electrónico.

## Contratos e invariantes
- `Email.de(String raw)`:
  - No nulo ni en blanco (`IllegalArgumentException`).
  - Se normaliza con `trim().toLowerCase()`.
  - No debe contener espacios internos.
  - Debe contener exactamente un `@`.
  - La parte local (antes de `@`) no debe estar vacía.
  - El dominio (después de `@`) no debe estar vacío, debe contener al menos un `.`, y no puede empezar ni terminar con `.`.
- `String valor()`, `String usuario()`, `String dominio()`.
- Implementá `equals`, `hashCode` y `toString()` (retorna `valor()`).
