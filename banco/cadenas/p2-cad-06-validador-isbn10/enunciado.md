# Validador de código ISBN-10

Implementá en el paquete `ar.unrn` la clase `ValidadorIsbn` con:

- `public static boolean esIsbn10Valido(String isbn)`

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: ISBN `0-306-40615-2`: sin guiones, cada dígito se multiplica por su peso (10 a 1). La suma es 132, múltiplo de 11: es válido.
type: trace_table
title: "esIsbn10Valido(\"0-306-40615-2\")"
operationHeader: Posición
operations: ["1", "2", "3", "4", "5", "6", "7", "8", "9", "10"]
columns: ["dígito", "peso", "producto", "suma"]
rows:
  - [0, 10, 0, 0]
  - [3, 9, 27, 27]
  - [0, 8, 0, 27]
  - [6, 7, 42, 69]
  - [4, 6, 24, 93]
  - [0, 5, 0, 93]
  - [6, 4, 24, 117]
  - [1, 3, 3, 120]
  - [5, 2, 10, 130]
  - [2, 1, 2, "132 → 132 % 11 = 0"]
```

## Reglas
- Si `isbn` es `null`, retorná `false`.
- Quitá guiones `'-'` y espacios en blanco.
- Debe quedar una cadena de exactamente 10 caracteres:
  - Los primeros 9 deben ser dígitos `'0'..'9'`.
  - El décimo puede ser un dígito `'0'..'9'` o `'X'`/`'x'` (que vale `10`).
- Calculá `suma = 10*d1 + 9*d2 + ... + 1*d10`. Es válido si y solo si `suma % 11 == 0`.
