# Validador de delimitadores balanceados

Implementá en el paquete `ar.unrn` la clase `ValidadorDelimitadores` con el método:

- `public boolean estaBalanceado(String expresion)`

El método debe verificar si todos los delimitadores `()`, `[]` y `{}` presentes en `expresion` abren y cierran en el orden correcto usando una pila.

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: `"([)]"` no está balanceado: al leer `)` el tope de la pila es `[`, que no es su apertura.
type: trace_table
title: "estaBalanceado(\"([)]\")"
operationHeader: Carácter
operations: ["(", "[", ")"]
columns: ["acción", "pila (base → tope)"]
rows:
  - ["apilar", "("]
  - ["apilar", "( ["]
  - ["el tope es [ y no coincide", "→ false"]
```

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class ValidadorDelimitadores {
    + estaBalanceado(String) : boolean
  }
}
```

## Reglas

- Los caracteres que no son delimitadores (letras, números, operadores, espacios) se ignoran.
- Una cadena vacía `""` está balanceada (`true`).
- Si `expresion == null`, debe lanzar `IllegalArgumentException`.
