# Doble cola (Deque) sobre arreglo circular

Implementá en el paquete `ar.unrn` la clase `DequeCircular<T>` que permita insertar y quitar elementos por ambos extremos en O(1) amortizado, redimensionando el arreglo circular al duplicar su capacidad cuando se llena.

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: Con capacidad 4, `agregarFrente("X")` sobre una deque cuyo frente estaba en 0 mueve el frente a `(0 − 1 + 4) % 4 = 3`: X queda en la celda 3 y A y B siguen en 0 y 1.
type: queue
variant: deque
title: "Deque después de agregarFrente(\"X\")"
capacity: 4
frontIndex: 3
values: ["X", "A", "B"]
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
  class DequeCircular<T> {
    + <<create>> DequeCircular()
    + agregarFrente(T) : void
    + agregarFondo(T) : void
    + quitarFrente() : T
    + quitarFondo() : T
    + verFrente() : T
    + verFondo() : T
    + tamanio() : int
    + estaVacia() : boolean
  }
}
```

## Requisitos

- `public DequeCircular()`: capacidad inicial `4`.
- `public void agregarFrente(T elemento)`
- `public void agregarFondo(T elemento)`
- `public T quitarFrente()`: lanza `IllegalStateException` si está vacío.
- `public T quitarFondo()`: lanza `IllegalStateException` si está vacío.
- `public T verFrente()`: lanza `IllegalStateException` si está vacío.
- `public T verFondo()`: lanza `IllegalStateException` si está vacío.
- `public int tamanio()`
- `public boolean estaVacia()`
