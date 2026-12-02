# Buffer Circular `BufferFijo<T>` con `Iterable<T>`

Implementá `BufferFijo<T> implements Iterable<T>` en `ar.unrn` con capacidad máxima fija (`capacidad > 0`):
- `void agregar(T elemento)`: agrega el elemento; si el buffer está lleno, sobrescribe el más antiguo.
- `int tamanio()`: cantidad actual de elementos (`<= capacidad`).
- `Iterator<T> iterator()`: recorre los elementos desde el más antiguo al más reciente, lanzando `NoSuchElementException` si no hay más elementos.

### 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: Un `BufferFijo` de capacidad 3 después de agregar A, B, C y D: D pisó a A (el más antiguo) y el iterador recorre B, C, D, del más antiguo al más reciente.
type: queue
variant: ring
title: "BufferFijo(3) después de agregar A, B, C y D"
capacity: 3
frontIndex: 1
values: ["B", "C", "D"]
```

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class BufferFijo<T> {
    + <<create>> BufferFijo(int)
    + agregar(T) : void
    + tamanio() : int
    + iterator() : Iterator<T>
  }
}
interface Iterable #f4f4f4
Iterable <|.. BufferFijo
```
