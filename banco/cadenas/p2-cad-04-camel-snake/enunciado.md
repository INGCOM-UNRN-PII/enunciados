# Conversión entre camelCase y snake_case

Implementá en el paquete `ar.unrn` la clase `ConversorCase` con:

- `public static String camelASnake(String camel)`
- `public static String snakeACamel(String snake)`

## Reglas
- Si la entrada es `null` o está en blanco, lanzá `IllegalArgumentException`.
- `camelASnake`: inserta `'_'` antes de cada letra mayúscula (excepto en el índice 0) y pasa todo a minúsculas (ej: `"miNombreVar"` -> `"mi_nombre_var"`, `"Nombre"` -> `"nombre"`).
- `snakeACamel`: divide por `'_'` ignorando guiones vacíos consecutivos o extremos; la primera palabra va en minúsculas y las siguientes capitalizadas (ej: `"mi_nombre_var"` -> `"miNombreVar"`). Si no quedan palabras válidas, lanzá `IllegalArgumentException`.
