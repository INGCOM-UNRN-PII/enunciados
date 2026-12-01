# Lista doblemente enlazada con iteración inversa

Implementá en el paquete `ar.unrn` la clase `ListaDoble<T>` utilizando nodos con referencias `anterior` y `siguiente`, manteniendo punteros `cabeza` y `cola`.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class ListaDoble<T> {
    + agregarInicio(T) : void
    + agregarFin(T) : void
    + eliminarInicio() : T
    + eliminarFin() : T
    + obtener(int) : T
    + recorrerAdelante() : List<T>
    + recorrerAtras() : List<T>
    + tamanio() : int
    + estaVacia() : boolean
  }
}
```

## Requisitos

- `public void agregarInicio(T elemento)`
- `public void agregarFin(T elemento)`
- `public T eliminarInicio()`: lanza `IllegalStateException` si está vacía.
- `public T eliminarFin()`: lanza `IllegalStateException` si está vacía.
- `public T obtener(int indice)`: optimizá el recorrido comenzando desde `cabeza` o `cola` según convenga. Lanza `IndexOutOfBoundsException` si el índice es inválido.
- `public java.util.List<T> recorrerAdelante()`
- `public java.util.List<T> recorrerAtras()`
- `public int tamanio()`
- `public boolean estaVacia()`
