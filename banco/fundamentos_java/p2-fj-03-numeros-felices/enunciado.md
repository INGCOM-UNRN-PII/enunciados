# Números Felices

Implementá en el paquete `ar.unrn` la clase `NumerosFelices` con:
- `public static boolean esFeliz(int n)`
- `public static int siguienteFeliz(int desde)`

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: 19 es feliz: la suma de los cuadrados de sus dígitos llega a 1. Un número no feliz entra en un ciclo (el de 4: 4 → 16 → 37 → 58 → 89 → 145 → 42 → 20 → 4).
type: trace_table
title: "¿Es feliz 19?"
operationHeader: Paso
operations: ["1", "2", "3", "4"]
columns: ["n", "suma de cuadrados de sus dígitos"]
rows:
  - [19, "1² + 9² = 82"]
  - [82, "8² + 2² = 68"]
  - [68, "6² + 8² = 100"]
  - [100, "1² + 0² + 0² = 1 → feliz"]
```

## Reglas
- Un número entero positivo es feliz si al reemplazarlo repetidamente por la suma de los cuadrados de sus dígitos se llega a `1`. Si entra en un ciclo sin llegar a `1`, no es feliz.
- Si `n <= 0` o `desde <= 0`, ambos métodos lanzan `IllegalArgumentException`.
- `siguienteFeliz(desde)` retorna el menor número feliz `>= desde`.
