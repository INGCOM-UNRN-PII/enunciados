# Validador de delimitadores balanceados

Implementá en el paquete `ar.unrn` la clase `ValidadorBalanceo` con:

- `public static boolean estaBalanceado(String expresion)`

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: Con una pila: cada apertura se apila; cada cierre tiene que coincidir con el tope, que se desapila. Al final la pila tiene que quedar vacía.
- type: trace_table
  title: "estaBalanceado(\"{[()]}\")"
  operationHeader: Carácter
  operations: ["{", "[", "(", ")", "]", "}"]
  columns: ["acción", "pila (base → tope)"]
  rows:
    - ["apilar", "{"]
    - ["apilar", "{ ["]
    - ["apilar", "{ [ ("]
    - ["coincide con ( → desapilar", "{ ["]
    - ["coincide con [ → desapilar", "{"]
    - ["coincide con { → desapilar", "(vacía) → balanceado"]
- type: stack
  title: "La pila después de leer \"{[(\""
  values: ["{", "[", "("]
  capacity: 4
  showAddresses: false
```

## Reglas
- Si `expresion` es `null`, retorná `false`.
- Cadena vacía `""` está balanceada (`true`).
- Validá el balanceo correcto de `()`, `[]` y `{}`. Cualquier otro carácter se ignora.
