# Pila genérica con nodos enlazados

Implementá en el paquete `ar.unrn` la clase `PilaEnlazada<T>` utilizando nodos simplemente enlazados (sin usar colecciones de `java.util`).

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class PilaEnlazada<T> {
    + <<create>> PilaEnlazada()
    + apilar(T) : void
    + desapilar() : T
    + cima() : T
    + estaVacia() : boolean
    + tamanio() : int
    + limpiar() : void
  }
}
```

## Requisitos

- `public PilaEnlazada()`
- `public void apilar(T elemento)`: agrega en la cima en O(1). Lanza `IllegalArgumentException` si `elemento == null`.
- `public T desapilar()`: quita y retorna el elemento de la cima en O(1). Lanza `IllegalStateException` si está vacía.
- `public T cima()`: retorna el elemento de la cima sin quitarlo. Lanza `IllegalStateException` si está vacía.
- `public boolean estaVacia()`
- `public int tamanio()`
- `public void limpiar()`: vacía la pila dejando el tamaño en 0.
