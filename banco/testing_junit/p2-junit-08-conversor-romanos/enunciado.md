# Conversor a Números Romanos

Implementá `ConversorRomanos` en `ar.unrn` con conversión bidireccional para el rango `[1, 3999]`.

## Métodos
- `public static String aRomano(int numero)`:
  - Si `numero < 1 || numero > 3999`, lanzá `IllegalArgumentException`.
- `public static int aArabigo(String romano)`:
  - Si `romano` es `null`, vacío o no representa un número romano canónico válido entre 1 y 3999, lanzá `IllegalArgumentException`.
