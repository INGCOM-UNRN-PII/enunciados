# Cola acotada con buffer circular

Implementá en el paquete `ar.unrn` la clase `ColaCircular<T>` que modele una cola FIFO de capacidad fija utilizando un arreglo circular con índices `frente`, `fin` y un contador de elementos.

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: Una cola de capacidad 5 con frente en el índice 3: los elementos A, B y C ocupan las celdas 3, 4 y 0 (el índice da la vuelta con `% capacidad`).
type: queue
variant: ring
title: "Cola circular: capacidad 5, frente 3, 3 elementos"
capacity: 5
frontIndex: 3
values: ["A", "B", "C"]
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
  class ColaCircular<T> {
    + <<create>> ColaCircular(int)
    + encolar(T) : void
    + desencolar() : T
    + frente() : T
    + estaVacia() : boolean
    + estaLlena() : boolean
    + tamanio() : int
    + capacidad() : int
  }
}
```

## Requisitos

- `public ColaCircular(int capacidad)`: si `capacidad <= 0`, lanza `IllegalArgumentException`.
- `public void encolar(T elemento)`: agrega al final. Lanza `IllegalArgumentException` si `elemento == null`, o `IllegalStateException` si la cola está llena.
- `public T desencolar()`: quita y devuelve el elemento del frente. Lanza `IllegalStateException` si está vacía.
- `public T frente()`: devuelve el elemento del frente sin quitarlo. Lanza `IllegalStateException` si está vacía.
- `public boolean estaVacia()`
- `public boolean estaLlena()`
- `public int tamanio()`
- `public int capacidad()`

## Casos borde

- Encolar y desencolar alternadamente superando la capacidad total acumulada (por ejemplo, capacidad 3, encolar 2, desencolar 2, encolar 3) debe envolver los índices correctamente usando aritmética modular.
