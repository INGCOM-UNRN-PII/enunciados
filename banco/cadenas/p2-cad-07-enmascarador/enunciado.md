# Enmascarador de datos sensibles

Implementá en el paquete `ar.unrn` la clase `EnmascaradorDatos` con:

- `public static String enmascararTarjeta(String numero)`
- `public static String enmascararEmail(String email)`

## Reglas
- `enmascararTarjeta`:
  - Extrae los dígitos del `numero` (ignorando espacios y guiones). Si `numero` es `null` o tiene menos de 4 dígitos o contiene caracteres distintos de dígitos, espacios y guiones, lanzá `IllegalArgumentException`.
  - Retorna `"****-****-****-<ultimos4>"` (siempre 3 grupos de `****-` seguidos de los últimos 4 dígitos).
- `enmascararEmail`:
  - Si `email` es `null` o no tiene exactamente un `'@'` con parte local no vacía y dominio no vacío, lanzá `IllegalArgumentException`.
  - Mantiene el primer carácter de la parte local, seguido de `"***"`, y luego `'@'` y el dominio intacto (ej: `"ana@unrn.edu.ar"` -> `"a***@unrn.edu.ar"`).
