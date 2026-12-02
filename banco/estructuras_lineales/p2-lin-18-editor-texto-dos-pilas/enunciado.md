# Editor de texto con cursor mediante dos pilas

Implementá en el paquete `ar.unrn` la clase `EditorTexto` usando dos pilas de caracteres (`Deque<Character>`): una para el texto a la izquierda del cursor y otra para el texto a la derecha del cursor.

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: El cursor está entre las dos pilas: escribir y borrar tocan el tope de `izquierda`; moverse pasa un carácter de una pila a la otra.
type: trace_table
title: "EditorTexto"
operationHeader: Operación
operations: ["escribir h, o, l, a", "moverIzquierda()", "moverIzquierda()", "borrar()"]
columns: ["izquierda (base → tope)", "derecha (tope → base)", "contenido()", "posicionCursor()"]
rows:
  - ["h o l a", "—", "hola", 4]
  - ["h o l", "a", "hola", 3]
  - ["h o", "l a", "hola", 2]
  - ["h", "l a", "hla", 1]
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
  class EditorTexto {
    + escribir(char) : void
    + borrar() : boolean
    + moverIzquierda() : boolean
    + moverDerecha() : boolean
    + posicionCursor() : int
    + contenido() : String
  }
}
```

## Requisitos

- `public void escribir(char c)`: inserta el carácter en la posición actual del cursor (a la izquierda).
- `public boolean borrar()`: elimina el carácter inmediatamente a la izquierda del cursor (backspace). Devuelve `true` si borró, `false` si el cursor estaba al inicio.
- `public boolean moverIzquierda()`: mueve el cursor una posición a la izquierda. Devuelve `true` si pudo moverse, `false` si ya estaba al principio.
- `public boolean moverDerecha()`: mueve el cursor una posición a la derecha. Devuelve `true` si pudo moverse, `false` si ya estaba al final.
- `public int posicionCursor()`: devuelve el índice actual del cursor (cantidad de caracteres a la izquierda).
- `public String contenido()`: devuelve el texto completo actual sin modificar el estado del editor.
