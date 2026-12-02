# Lista autoajustable con heurística Move-to-Front

Implementá en el paquete `ar.unrn` la clase `ListaAutoajustable<T>` mediante una lista enlazada simple propia que aplique la heurística **Move-to-Front (MTF)**: cada vez que un elemento es encontrado mediante `buscar`, se mueve al inicio de la lista para acelerar futuros accesos.

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: Move-to-Front: cada búsqueda exitosa lleva el elemento al frente, así los que se buscan seguido quedan más cerca.
type: trace_table
title: "ListaAutoajustable"
operationHeader: Operación
operations: ["agregar a, b, c, d", "buscar(c)", "buscar(d)", "buscar(c)"]
columns: ["lista (frente → final)", "devuelve"]
rows:
  - ["a b c d", "—"]
  - ["c a b d", "true"]
  - ["d c a b", "true"]
  - ["c d a b", "true"]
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
  class ListaAutoajustable<T> {
    + agregar(T) : void
    + buscar(T) : boolean
    + eliminar(T) : boolean
    + aLista() : List<T>
    + tamanio() : int
  }
}
```

## Requisitos

- `public void agregar(T elemento)`: inserta el elemento al final de la lista si no está presente (sin duplicados). Si `elemento == null`, lanza `IllegalArgumentException`. Devuelve `void`.
- `public boolean buscar(T elemento)`: busca el elemento; si existe, lo mueve a la primera posición y devuelve `true`; si no existe, devuelve `false`. Si `elemento == null`, lanza `IllegalArgumentException`.
- `public boolean eliminar(T elemento)`: elimina la primera ocurrencia si existe y devuelve `true`, o `false` si no está.
- `public List<T> aLista()`: devuelve una `List<T>` inmutable con el orden actual de los elementos desde el frente hasta el final.
- `public int tamanio()`
