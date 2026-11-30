# Validador de delimitadores balanceados

Implementá en el paquete `ar.unrn` la clase `ValidadorBalanceo` con:

- `public static boolean estaBalanceado(String expresion)`

## Reglas
- Si `expresion` es `null`, retorná `false`.
- Cadena vacía `""` está balanceada (`true`).
- Validá el balanceo correcto de `()`, `[]` y `{}`. Cualquier otro carácter se ignora.
