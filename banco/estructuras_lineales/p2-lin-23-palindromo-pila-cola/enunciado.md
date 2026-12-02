# Verificador de palíndromos con pila y cola

Implementá en el paquete `ar.unrn` la clase `VerificadorPalindromo` con el método estático:

- `public static boolean esPalindromo(String texto)`

Debe verificar si `texto` es un palíndromo utilizando explícitamente una pila y una cola (`ArrayDeque`).

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: Con los caracteres de "Oso" ya normalizados (o, s, o) en una pila y en una cola: la pila los devuelve desde el final y la cola desde el principio; si todos coinciden, es palíndromo.
type: trace_table
title: "esPalindromo(\"Oso\")"
operationHeader: Paso
operations: ["1", "2", "3"]
columns: ["desapilar()", "desencolar()", "¿iguales?"]
rows: [["o", "o", "sí"], ["s", "s", "sí"], ["o", "o", "sí"]]
```

## Reglas

- Ignorá todos los caracteres que no sean letras o dígitos (`Character.isLetterOrDigit(c)`).
- Compará sin distinguir mayúsculas de minúsculas (`Character.toLowerCase(c)`).
- Si `texto == null`, lanza `IllegalArgumentException`.
- Una cadena vacía o sin caracteres alfanuméricos se considera palíndromo (`true`).
