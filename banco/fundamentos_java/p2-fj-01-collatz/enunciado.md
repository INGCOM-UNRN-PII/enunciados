# Secuencia de Collatz

Implementá en el paquete `ar.unrn` la clase `Collatz` con los métodos estáticos:

- `public static int pasosHastaUno(int n)`
- `public static long maximoEnSecuencia(int n)`

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: Secuencia de Collatz desde `n = 6`: par se divide por 2, impar pasa a `3·n + 1`. Llega a 1 en 8 pasos y el máximo alcanzado es 16.
type: trace_table
title: "Collatz desde n = 6"
operationHeader: Paso
operations: ["0", "1", "2", "3", "4", "5", "6", "7", "8"]
columns: ["actual", "¿par?", "siguiente"]
rows:
  - [6, "sí", "6 / 2 = 3"]
  - [3, "no", "3·3 + 1 = 10"]
  - [10, "sí", 5]
  - [5, "no", 16]
  - [16, "sí", 8]
  - [8, "sí", 4]
  - [4, "sí", 2]
  - [2, "sí", 1]
  - [1, "—", "fin"]
```

## Reglas
- Si `n <= 0`, ambos métodos deben lanzar `IllegalArgumentException`.
- Regla de Collatz: si el número actual es par, se divide por `2`; si es impar, se reemplaza por `3 * actual + 1` (usá `long` internamente para evitar overflow).
- `pasosHastaUno(1)` retorna `0`.
- `maximoEnSecuencia(n)` incluye al propio `n` y retorna el mayor valor alcanzado hasta llegar a `1`.
