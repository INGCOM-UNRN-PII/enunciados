# Eliminación de nodos y búsqueda por rango en BST

Implementá en el paquete `ar.unrn` la clase `ArbolRangoBST<T extends Comparable<T>>` soportando eliminación de nodos (hoja, un hijo, dos hijos usando sucesor inorden) y consulta eficiente por rango cerrado `[desde, hasta]`.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class ArbolRangoBST<T extends Comparable<T>> {
    + insertar(T) : void
    + eliminar(T) : boolean
    + contiene(T) : boolean
    + enRango(T, T) : List<T>
    + inorden() : List<T>
  }
}
```

## Requisitos

- `public void insertar(T valor)`
- `public boolean eliminar(T valor)`: elimina `valor` si existe y devuelve `true`; devuelve `false` si no existe (o si `valor == null`).
- `public boolean contiene(T valor)`
- `public java.util.List<T> enRango(T desde, T hasta)`: devuelve en orden ascendente todos los elementos `x` tales que `desde <= x <= hasta`. Si `desde == null` o `hasta == null` o `desde.compareTo(hasta) > 0`, lanza `IllegalArgumentException`.
- `public java.util.List<T> inorden()`
