# Pila genérica sobre arreglo redimensionable

Implementá en el paquete `ar.unrn` la clase genérica `PilaArreglo<T>` que modele una pila (LIFO) respaldada por un arreglo interno que crece dinámicamente cuando se queda sin espacio.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class PilaArreglo<T> {
    + <<create>> PilaArreglo()
    + <<create>> PilaArreglo(int)
    + apilar(T) : void
    + desapilar() : T
    + cima() : T
    + estaVacia() : boolean
    + tamanio() : int
    + capacidadActual() : int
  }
}
```

## Requisitos de diseño

- Paquete: `ar.unrn`
- Constructores:
  - `public PilaArreglo()`: inicia con una capacidad por defecto de `8`.
  - `public PilaArreglo(int capacidadInicial)`: inicia con la capacidad indicada. Si `capacidadInicial <= 0`, debe lanzar `IllegalArgumentException`.
- Métodos públicos:
  - `public void apilar(T elemento)`: agrega `elemento` en la cima. Si `elemento == null`, lanza `IllegalArgumentException`. Si el arreglo está lleno, duplica su capacidad antes de insertar.
  - `public T desapilar()`: remueve y devuelve el elemento en la cima. Si la pila está vacía, lanza `IllegalStateException`.
  - `public T cima()`: devuelve el elemento en la cima sin removerlo. Si la pila está vacía, lanza `IllegalStateException`.
  - `public boolean estaVacia()`: indica si la pila no tiene elementos.
  - `public int tamanio()`: devuelve la cantidad actual de elementos.
  - `public int capacidadActual()`: devuelve la longitud actual del arreglo interno.

## Casos borde

- Apilar más elementos que la capacidad inicial debe duplicar la capacidad sin perder elementos ni alterar el orden LIFO.
- Desapilar o consultar `cima()` en pila vacía debe lanzar `IllegalStateException`.
