# Detector de anagramas

Implementá en el paquete `ar.unrn` la clase `DetectorAnagramas` con:

- `public static boolean sonAnagramas(String a, String b)`

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: "Roma" y "amor" son anagramas: ignorando mayúsculas, cada letra aparece la misma cantidad de veces en las dos.
type: trace_table
title: "Frecuencias de \"Roma\" y \"amor\""
operationHeader: Letra
operations: ["a", "m", "o", "r"]
columns: ["en \"Roma\"", "en \"amor\""]
rows: [[1, 1], [1, 1], [1, 1], [1, 1]]
```

## Reglas
- Si `a` o `b` es `null`, retorná `false`.
- Ignorá espacios en blanco y diferencias entre mayúsculas y minúsculas.
- Si luego de quitar espacios alguna cadena queda vacía, retorná `false`.
- Retorná `true` si ambas cadenas tienen exactamente las mismas letras con la misma frecuencia.
