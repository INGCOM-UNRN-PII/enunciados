# Expansor y Compactador de Rangos

Implementá en el paquete `ar.unrn` la clase `ExpansorRangos` con:
- `public static int[] expandir(String especificacion)`
- `public static String compactar(int[] numeros)`

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: `expandir("1-3,5,7-9")` y su inversa: `compactar` agrupa las corridas de 2 o más consecutivos como `inicio-fin`.
type: array
title: "expandir(\"1-3,5,7-9\")"
values: [1, 2, 3, 5, 7, 8, 9]
range: {start: 0, stop: 3, label: "1-3"}
```

## Reglas
- `expandir`: recibe una especificación separada por comas, ej. `"1-3,5,7-9"`, ignorando espacios alrededor de tokens.
  - Si `especificacion == null`, está en blanco, o algún segmento es inválido (vacío, no numérico, rango invertido `a > b`), lanza `IllegalArgumentException`.
  - Retorna los números expandidos en orden de aparición.
- `compactar`: recibe un arreglo ordenado estrictamente creciente (sin duplicados). Si `numeros == null` o no es estrictamente creciente, lanza `IllegalArgumentException`. Si está vacío, retorna `""`.
  - Agrupa secuencias consecutivas de **2 o más** números como `"inicio-fin"` y números aislados como `"n"`, unidos por `","`.
