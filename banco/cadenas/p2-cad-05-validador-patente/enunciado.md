# Validador y normalizador de patentes argentinas

Implementá en el paquete `ar.unrn` la clase `ValidadorPatente` con:

- `public static boolean esPatenteArgentinaValida(String patente)`
- `public static String normalizar(String patente)`

## Reglas
- Quitá todos los espacios en blanco y pasá a mayúsculas antes de validar.
- Formatos válidos (letras ASCII `A-Z`, dígitos `0-9`):
  - Viejo: 3 letras + 3 dígitos (ej: `ABC123`).
  - Mercosur: 2 letras + 3 dígitos + 2 letras (ej: `AB123CD`).
- `esPatenteArgentinaValida`: retorna `false` si es `null` o no coincide con ninguno de los dos formatos.
- `normalizar`: si es válida, retorna la patente en mayúsculas sin espacios; si no, lanzá `IllegalArgumentException`.
