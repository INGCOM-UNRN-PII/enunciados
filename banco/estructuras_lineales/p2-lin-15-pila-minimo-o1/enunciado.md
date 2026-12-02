# Pila con consulta de mínimo en O(1)

Implementá en el paquete `ar.unrn` la clase `PilaConMinimo<T extends Comparable<T>>` que soporte las operaciones clásicas de pila y además permita obtener el elemento mínimo actual en tiempo **O(1)**.

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: Lo que tiene que devolver `minimo()` después de cada operación, incluido el caso del mínimo duplicado: al desapilar uno de los 3, el mínimo sigue siendo 3.
type: trace_table
title: "PilaConMinimo"
operationHeader: Operación
operations: ["apilar(5)", "apilar(3)", "apilar(7)", "apilar(3)", "desapilar()", "desapilar()", "desapilar()"]
columns: ["pila (base → tope)", "minimo()"]
rows:
  - ["5", 5]
  - ["5 3", 3]
  - ["5 3 7", 3]
  - ["5 3 7 3", 3]
  - ["5 3 7", 3]
  - ["5 3", 3]
  - ["5", 5]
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
  class PilaConMinimo<T extends Comparable<T>> {
    + apilar(T) : void
    + desapilar() : T
    + tope() : T
    + minimo() : T
    + estaVacia() : boolean
    + tamanio() : int
  }
}
```

## Requisitos

- `public void apilar(T elemento)`: apila el elemento. Si es `null`, lanza `IllegalArgumentException`.
- `public T desapilar()`: desapila y devuelve el tope. Si está vacía, lanza `NoSuchElementException`.
- `public T tope()`: devuelve el tope sin desapilar. Si está vacía, lanza `NoSuchElementException`.
- `public T minimo()`: devuelve el elemento mínimo actual de la pila en O(1). Si está vacía, lanza `NoSuchElementException`.
- `public boolean estaVacia()`
- `public int tamanio()`

## Caso borde

Si el mínimo actual aparece duplicado en la pila y se desapila una ocurrencia, `minimo()` debe seguir devolviendo ese valor mientras quede al menos otra ocurrencia.
