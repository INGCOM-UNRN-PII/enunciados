# Justificador de Texto

Implementá en el paquete `ar.unrn` la clase `JustificadorTexto` con:
- `public static List<String> justificar(String texto, int ancho)`

## Reglas
- `texto` no puede ser `null`, y `ancho >= 1`. Si alguna palabra individual supera `ancho`, lanza `IllegalArgumentException`.
- Dividí `texto` por espacios en blanco (`\s+`). Si no hay palabras, retorna lista vacía.
- Cada línea (excepto la última, o líneas de una sola palabra) se justifica exactamente a `ancho` caracteres distribuyendo los espacios sobrantes entre los huecos de izquierda a derecha (los primeros `extra % huecos` reciben 1 espacio más).
- La última línea (y toda línea de 1 sola palabra) se alinea a la izquierda con un único espacio entre palabras y rellenada con espacios a la derecha hasta completar `ancho`.
