# Tokenizador de Expresiones Aritméticas

Implementá en el paquete `ar.unrn` la clase `TokenizadorExpresiones` con:
- `public static List<String> tokenizar(String expresion)`

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: `tokenizar("3 * (4.5 - 2)")`: los espacios se descartan y cada número (entero o decimal), operador y paréntesis es un token.
type: array
title: "Tokens de \"3 * (4.5 - 2)\""
values: ["3", "*", "(", "4.5", "-", "2", ")"]
```

## Reglas
- Si `expresion == null`, lanza `IllegalArgumentException`.
- Separá la expresión en tokens:
  - Números enteros o decimales (`[0-9]+(\.[0-9]+)?`). Un punto suelto (ej. `"3."` o `".5"` o `"1.2.3"`) es inválido y debe lanzar `IllegalArgumentException`.
  - Operadores de un carácter: `+`, `-`, `*`, `/`.
  - Paréntesis: `(`, `)`.
- Ignorá espacios en blanco.
- Ante cualquier carácter no reconocido, lanza `IllegalArgumentException`.
