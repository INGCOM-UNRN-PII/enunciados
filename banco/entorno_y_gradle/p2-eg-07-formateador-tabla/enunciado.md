# Formateador de tabla por consola

Implementá en el paquete `ar.unrn` la clase `FormateadorConsola` con:

- `public static String formatearFila(String nombre, int nota)`
- `public static String separador(int ancho, char simbolo)`

## Reglas
- `formatearFila`:
  - `nombre` no puede ser `null` ni estar en blanco (si lo es, lanzá `IllegalArgumentException`).
  - `nota` debe ser `-1` (ausente) o estar entre `0` y `10` inclusive (si no, lanzá `IllegalArgumentException`).
  - Formatea el nombre alineado a la izquierda en exactamente 20 caracteres (si excede 20, se recorta a 20), seguido de `" | "` y luego la nota alineada a la derecha en 3 caracteres (`"N/A"` si `nota == -1`).
- `separador`:
  - `ancho` debe ser `>= 0` (si es negativo, lanzá `IllegalArgumentException`).
  - Retorna `simbolo` repetido `ancho` veces.
