# Historial de navegación con atrás y adelante

Implementá en el paquete `ar.unrn` la clase `HistorialNavegador` utilizando dos pilas para modelar la navegación web (`atras` y `adelante`).

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: Dos pilas alrededor de la página actual: ir atrás pasa la actual a `adelante`; visitar una página nueva vacía `adelante`.
type: trace_table
title: "Navegación desde \"a\""
operationHeader: Operación
operations: ["inicio", "visitar(b)", "visitar(c)", "atras()", "atras()", "adelante()", "visitar(d)"]
columns: ["atrás (base → tope)", "actual", "adelante (base → tope)"]
rows:
  - ["—", "a", "—"]
  - ["a", "b", "—"]
  - ["a b", "c", "—"]
  - ["a", "b", "c"]
  - ["—", "a", "c b"]
  - ["a", "b", "c"]
  - ["a b", "d", "— (se limpió)"]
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
  class HistorialNavegador {
    + <<create>> HistorialNavegador(String)
    + visitar(String) : void
    + atras() : String
    + adelante() : String
    + urlActual() : String
    + puedeIrAtras() : boolean
    + puedeIrAdelante() : boolean
  }
}
```

## Requisitos

- `public HistorialNavegador(String urlInicial)`: inicia en `urlInicial`. Lanza `IllegalArgumentException` si es nula o en blanco.
- `public void visitar(String url)`: navega a `url`, guardando la página actual en la pila de atrás y limpiando la pila de adelante. Lanza `IllegalArgumentException` si `url` es nula o en blanco.
- `public String atras()`: retrocede una página y la devuelve. Si no hay páginas atrás, lanza `IllegalStateException`.
- `public String adelante()`: avanza una página y la devuelve. Si no hay páginas adelante, lanza `IllegalStateException`.
- `public String urlActual()`
- `public boolean puedeIrAtras()`
- `public boolean puedeIrAdelante()`
