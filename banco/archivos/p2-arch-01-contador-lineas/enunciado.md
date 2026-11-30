# Contador de líneas no vacías y palabras en UTF-8

Implementá en el paquete `ar.unrn` la clase `ContadorLineas` con:

- `public static int contarLineasNoVacias(Path archivo) throws IOException`
- `public static int contarPalabras(Path archivo) throws IOException`

## Reglas
- Si `archivo == null`, lanzá `IllegalArgumentException`.
- Leé el archivo en `StandardCharsets.UTF_8` usando `Files.newBufferedReader` o `Files.readAllLines`.
- `contarLineasNoVacias`: cuenta las líneas que no estén en blanco (`!linea.isBlank()`).
- `contarPalabras`: divide cada línea no vacía por espacios en blanco (`\s+`) y suma la cantidad de tokens.
