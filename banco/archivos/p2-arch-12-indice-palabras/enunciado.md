# Generador de índice de frecuencia de palabras en archivo

Implementá en el paquete `ar.unrn` la clase `IndiceInvertidoArchivo` con:

- `public static int generarIndice(Path origen, Path destino) throws IOException`

## Reglas
- Si `origen == null` o `destino == null`, lanzá `IllegalArgumentException`.
- Leé `origen` en UTF-8. Extraé palabras (secuencias contiguas de `Character.isLetterOrDigit`) en minúsculas (`Locale.ROOT`).
- Escribí en `destino` (UTF-8) cada palabra única ordenada alfabéticamente con formato `"<palabra>: <cantidad>"`.
- Retorná la cantidad de palabras únicas escritas.
