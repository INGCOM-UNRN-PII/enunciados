# Validador y Formateador de CUIT

Implementá en el paquete `ar.unrn` la clase `ValidadorCuit` con:
- `public static boolean esCuitValido(String cuit)`
- `public static String formatearCuit(String cuit)`

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: Módulo 11 sobre `20-12345678-6`: la suma de los productos es 148, `148 % 11 = 5` y el dígito verificador es `11 − 5 = 6`, el último del CUIT.
type: trace_table
title: "esCuitValido(\"20-12345678-6\")"
operationHeader: Dígito
operations: ["1", "2", "3", "4", "5", "6", "7", "8", "9", "10"]
columns: ["valor", "multiplicador", "producto", "suma"]
rows:
  - [2, 5, 10, 10]
  - [0, 4, 0, 10]
  - [1, 3, 3, 13]
  - [2, 2, 4, 17]
  - [3, 7, 21, 38]
  - [4, 6, 24, 62]
  - [5, 5, 25, 87]
  - [6, 4, 24, 111]
  - [7, 3, 21, 132]
  - [8, 2, 16, 148]
```

## Reglas
- Acepta CUIT como 11 dígitos continuos (`"20123456786"`) o con guiones (`"20-12345678-6"`). Si es `null` o no tiene exactamente uno de esos formatos, `esCuitValido` retorna `false`.
- Algoritmo módulo 11 (AFIP): multiplicadores `[5, 4, 3, 2, 7, 6, 5, 4, 3, 2]` sobre los primeros 10 dígitos. `resto = suma % 11`; `dv = 11 - resto` (si `dv == 11`, `dv = 0`; si `dv == 10`, `dv = 9`). Debe coincidir con el dígito 11.
- `formatearCuit(cuit)`: si el CUIT es válido, retorna `"XX-XXXXXXXX-X"`; si no, lanza `IllegalArgumentException`.
