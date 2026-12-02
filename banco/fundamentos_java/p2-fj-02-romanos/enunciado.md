# Conversión a números romanos

Implementá en el paquete `ar.unrn` la clase `NumerosRomanos` con:

- `public static String aRomano(int numero)`

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: Conversión de 1994: en cada paso se toma el mayor valor de la tabla (con los sustractivos `CM`, `XC`, `IV`…) que entra en lo que falta.
type: trace_table
title: "aRomano(1994)"
operationHeader: Paso
operations: ["1", "2", "3", "4"]
columns: ["restante", "mayor valor que entra", "acumulado"]
rows:
  - [1994, "1000 → M", "M"]
  - [994, "900 → CM", "MCM"]
  - [94, "90 → XC", "MCMXC"]
  - [4, "4 → IV", "MCMXCIV"]
```

## Reglas
- Soporta enteros entre `1` y `3999` inclusive. Si está fuera de ese rango, lanzá `IllegalArgumentException`.
- Utilizá notación sustractiva estándar (`IV`, `IX`, `XL`, `XC`, `CD`, `CM`).
