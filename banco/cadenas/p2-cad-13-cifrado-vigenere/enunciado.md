# Cifrado de Vigenère

Implementá en el paquete `ar.unrn` la clase `CifradoVigenere` con:
- `public static String cifrar(String texto, String clave)`
- `public static String descifrar(String texto, String clave)`

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: Vigenère con clave LIMON: cada letra se desplaza según la letra de la clave que le toca (A = 0, L = 11…), y la clave se repite. Un carácter que no es letra no consume clave.
type: trace_table
title: "cifrar(\"ATACAR\", \"LIMON\")"
operationHeader: Letra
operations: ["A", "T", "A", "C", "A", "R"]
columns: ["clave", "desplazamiento", "cifrada"]
rows:
  - ["L", 11, "L"]
  - ["I", 8, "B"]
  - ["M", 12, "M"]
  - ["O", 14, "Q"]
  - ["N", 13, "N"]
  - ["L", 11, "C"]
```

## Reglas
- `texto` no puede ser `null`. `clave` no puede ser `null`, vacía ni contener caracteres fuera de `A-Z`/`a-z`. Si no cumple, lanza `IllegalArgumentException`.
- Solo se cifran/descifran las letras ASCII `A-Z` y `a-z`, preservando su mayúscula/minúscula original.
- Cualquier otro carácter (espacios, números, signos) se deja intacto **sin consumir** una posición de la clave.
