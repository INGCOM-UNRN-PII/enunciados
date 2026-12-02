# Distancia de Hamming y Levenshtein

Implementá en el paquete `ar.unrn` la clase `DistanciaEdicion` con:
- `public static int distanciaHamming(String a, String b)`
- `public static int distanciaLevenshtein(String a, String b)`

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: Levenshtein entre "casa" y "cosas": cada celda es la distancia entre los prefijos; el camino resaltado da las operaciones (una sustitución y una inserción: distancia 2).
type: dp_table
title: "distanciaLevenshtein(\"casa\", \"cosas\")"
problem: edit
a: casa
b: cosas
```

## Reglas
- Ambos métodos lanzan `IllegalArgumentException` si `a == null` o `b == null`.
- `distanciaHamming(a, b)`: requiere `a.length() == b.length()` (si difieren, lanza `IllegalArgumentException`). Retorna la cantidad de posiciones donde los caracteres difieren.
- `distanciaLevenshtein(a, b)`: retorna el mínimo número de operaciones (inserción, eliminación o sustitución de 1 carácter) para transformar `a` en `b`.
