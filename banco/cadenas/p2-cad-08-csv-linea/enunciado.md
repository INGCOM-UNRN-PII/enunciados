# Parser de línea CSV con comillas

Implementá en el paquete `ar.unrn` la clase `ParserLineaCsv` con:

- `public static List<String> dividirCampos(String linea)`

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: Los campos de `1,"Pérez, Ana","dice ""hola"""`: la coma entre comillas es parte del campo y `""` adentro es una comilla literal.
type: array
title: "dividirCampos(linea)"
values: ["1", "Pérez, Ana", "dice \"hola\""]
```

## Reglas
- Si `linea` es `null`, lanzá `IllegalArgumentException`.
- Si `linea` es `""`, retorná una lista vacía (`List.of()`).
- Separá por comas `','`.
- Si un campo comienza con `'"'`, se considera entrecomillado hasta su comilla de cierre:
  - Las comas dentro de comillas forman parte del campo.
  - Dos comillas seguidas `""` dentro de un campo entrecomillado representan una comilla literal `'"'`.
  - Si una comilla de apertura no tiene cierre, lanzá `IllegalArgumentException`.
