# Conversor de Base Numérica

Implementá en el paquete `ar.unrn` la clase `ConversorBase` con:
- `public static String aBase(int numero, int base)`
- `public static int desdeBase(String texto, int base)`

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: `aBase(156, 16)`: divisiones sucesivas por la base; los restos, leídos de abajo hacia arriba, son los dígitos (`12` es `C`): `9C`.
type: trace_table
title: "aBase(156, 16)"
operationHeader: División
operations: ["1", "2"]
columns: ["número", "cociente", "resto", "dígito"]
rows:
  - [156, 9, 12, "C"]
  - [9, 0, 9, "9"]
```

## Reglas
- `base` debe estar entre `2` y `36` inclusive. Si no, lanza `IllegalArgumentException`.
- Usá dígitos `0-9` y letras mayúsculas `A-Z` para valores `10..35`.
- Ambos métodos deben soportar el signo negativo `'-'` al comienzo (sin `Integer.toString`/`parseInt` en `aBase`/`desdeBase`).
- `desdeBase`: ignora espacios alrededor del texto, acepta letras en minúscula o mayúscula, y si `texto == null`, está vacío, tiene solo `"-"`, contiene un carácter inválido para esa `base` o produce overflow de `int`, lanza `IllegalArgumentException`.
