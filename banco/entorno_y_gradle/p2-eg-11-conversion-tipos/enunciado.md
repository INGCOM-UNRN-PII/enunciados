# Conversión segura de tipos y porcentajes

Implementá en el paquete `ar.unrn` la clase `ConversorTipos` con:

- `public static int aEnteroSeguro(long valor)`
- `public static double porcentaje(int parte, int total)`

## Reglas
- `aEnteroSeguro`: si `valor` está fuera de `[Integer.MIN_VALUE, Integer.MAX_VALUE]`, lanzá `ArithmeticException`; si no, retorná `(int) valor`.
- `porcentaje`: `total` debe ser `> 0` y `0 <= parte <= total` (si no, lanzá `IllegalArgumentException`). Retorna `(parte * 100.0) / total` redondeado a 2 decimales (`Math.round(val * 100.0) / 100.0`).
