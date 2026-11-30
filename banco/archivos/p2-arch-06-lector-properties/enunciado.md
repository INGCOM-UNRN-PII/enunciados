# Lector de archivo de propiedades clave=valor

Implementá en el paquete `ar.unrn` la clase `LectorPropiedades` con:

- `public static Map<String, String> cargar(Path archivo) throws IOException`

## Reglas
- Si `archivo == null`, lanzá `IllegalArgumentException`.
- Leé el archivo en UTF-8.
- Ignorá líneas en blanco y líneas cuyo primer carácter no blanco sea `'#'`.
- Cada línea válida debe contener `'='`. Separá por el **primer** `'='` (el valor puede contener `'='`).
- Recortá espacios extremos de clave y valor. Si la clave queda vacía o una línea válida no tiene `'='`, lanzá `IllegalArgumentException`.
