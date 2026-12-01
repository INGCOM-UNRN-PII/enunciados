# Tokenizador de Expresiones Aritméticas

Implementá en el paquete `ar.unrn` la clase `TokenizadorExpresiones` con:
- `public static List<String> tokenizar(String expresion)`

## Reglas
- Si `expresion == null`, lanza `IllegalArgumentException`.
- Separá la expresión en tokens:
  - Números enteros o decimales (`[0-9]+(\.[0-9]+)?`). Un punto suelto (ej. `"3."` o `".5"` o `"1.2.3"`) es inválido y debe lanzar `IllegalArgumentException`.
  - Operadores de un carácter: `+`, `-`, `*`, `/`.
  - Paréntesis: `(`, `)`.
- Ignorá espacios en blanco.
- Ante cualquier carácter no reconocido, lanza `IllegalArgumentException`.
