# Detector de anagramas

Implementá en el paquete `ar.unrn` la clase `DetectorAnagramas` con:

- `public static boolean sonAnagramas(String a, String b)`

## Reglas
- Si `a` o `b` es `null`, retorná `false`.
- Ignorá espacios en blanco y diferencias entre mayúsculas y minúsculas.
- Si luego de quitar espacios alguna cadena queda vacía, retorná `false`.
- Retorná `true` si ambas cadenas tienen exactamente las mismas letras con la misma frecuencia.
