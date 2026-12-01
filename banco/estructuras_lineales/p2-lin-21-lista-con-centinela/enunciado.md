# Lista doblemente enlazada con nodo centinela

Implementá en el paquete `ar.unrn` la clase `ListaConCentinela<T>` utilizando un único nodo centinela circular (`head`/`tail` unificados en un nodo `centinela` donde `centinela.siguiente` es el primero y `centinela.anterior` es el último).

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class ListaConCentinela<T> {
    + <<create>> ListaConCentinela()
    + agregarPrimero(T) : void
    + agregarUltimo(T) : void
    + eliminarPrimero() : T
    + eliminarUltimo() : T
    + contiene(T) : boolean
    + tamanio() : int
    + estaVacia() : boolean
  }
}
```

## Requisitos

- `public void agregarPrimero(T elemento)` y `public void agregarUltimo(T elemento)`: si `elemento == null`, lanzan `IllegalArgumentException`.
- `public T eliminarPrimero()` y `public T eliminarUltimo()`: extraen y devuelven el elemento correspondiente; si está vacía, lanzan `NoSuchElementException`.
- `public boolean contiene(T elemento)`: devuelve `true` si está presente (`false` si es `null` o no está).
- `public int tamanio()` y `public boolean estaVacia()`.
