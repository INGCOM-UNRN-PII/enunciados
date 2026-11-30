# Lector de flags de línea de comandos

Implementá en el paquete `ar.unrn` la clase `LectorFlags` con:

- `public static boolean tieneSwitch(String[] args, String nombreSwitch)`
- `public static String buscarFlag(String[] args, String nombreFlag)`

## Reglas
- Si `nombreSwitch` o `nombreFlag` es `null` o está en blanco, lanzá `IllegalArgumentException`.
- Si `args` es `null`, `tieneSwitch` retorna `false` y `buscarFlag` retorna `null`.
- `tieneSwitch`: retorna `true` si algún elemento de `args` coincide exactamente con `nombreSwitch`.
- `buscarFlag`: busca `--<nombre>` en forma `--nombre=valor` o `--nombre valor` (dos elementos consecutivos, donde `nombreFlag` ya incluye o no `--`: asumí que `nombreFlag` se pasa con su prefijo exacto, por ej. `"--env"`).
  - Si encuentra `--env=prod`, retorna `"prod"`.
  - Si encuentra `"--env"` seguido de otro argumento no nulo, retorna ese siguiente argumento.
  - Si no lo encuentra o falta el valor al final, retorna `null`.
