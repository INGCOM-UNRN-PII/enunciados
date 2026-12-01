# Árbol N-ario Genérico

Implementá `NodoArbol<T>` y `ArbolNario<T>` en `ar.unrn`.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class ArbolNario<T> {
    + <<create>> ArbolNario(T)
    + raiz() : NodoArbol<T>
    + preorden() : List<T>
    + porNiveles() : List<T>
    + altura() : int
    + cantidadNodos() : int
    + buscar(Predicate<?super T>) : Optional<NodoArbol<T>>
  }
  class NodoArbol<T> {
    + <<create>> NodoArbol(T)
    + valor() : T
    + hijos() : List<NodoArbol<T>>
    + agregarHijo(T) : NodoArbol<T>
  }
}
ArbolNario ..> NodoArbol
```

## Requisitos
- `NodoArbol<T>`:
  - `T valor()`, `List<NodoArbol<T>> hijos()` (retorna lista inmutable).
  - `NodoArbol<T> agregarHijo(T valor)`: `valor != null` (`IllegalArgumentException`), crea y retorna el nuevo nodo hijo.
- `ArbolNario<T>(T valorRaiz)`:
  - `valorRaiz != null` (`IllegalArgumentException`).
  - `NodoArbol<T> raiz()`.
  - `List<T> preorden()`: recorrido en preorden (raíz, luego hijos de izquierda a derecha).
  - `List<T> porNiveles()`: recorrido BFS por niveles.
  - `int altura()`: cantidad de nodos en el camino más largo desde la raíz hasta una hoja (un árbol con solo raíz tiene altura `1`).
  - `int cantidadNodos()`.
  - `Optional<NodoArbol<T>> buscar(Predicate<? super T> predicado)`: busca en BFS el primer nodo que cumpla el predicado.
