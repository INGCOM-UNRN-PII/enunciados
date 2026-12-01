# Cola genérica con nodos enlazados

Implementá en el paquete `ar.unrn` la clase `ColaEnlazada<T>` manteniendo referencias al primer y último nodo para garantizar inserción y extracción en O(1).

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class ColaEnlazada<T> {
    + <<create>> ColaEnlazada()
    + encolar(T) : void
    + desencolar() : T
    + frente() : T
    + estaVacia() : boolean
    + tamanio() : int
    + limpiar() : void
  }
}
```

## Requisitos

- `public ColaEnlazada()`
- `public void encolar(T elemento)`: lanza `IllegalArgumentException` si `elemento == null`.
- `public T desencolar()`: lanza `IllegalStateException` si está vacía.
- `public T frente()`: lanza `IllegalStateException` si está vacía.
- `public boolean estaVacia()`
- `public int tamanio()`
- `public void limpiar()`
