# Lista simplemente enlazada genérica

Implementá en el paquete `ar.unrn` la clase `ListaSimple<T>` usando nodos propios simplemente enlazados (sin delegar en `ArrayList` ni `LinkedList` para el almacenamiento interno).

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: `insertarEn(2, "X")`: se recorre hasta el nodo anterior a la posición (índice 1) y el nuevo nodo se engancha entre ese y su siguiente.
- type: object_heap
  title: "Antes: el nodo anterior a la posición 2 es el de B"
  frames:
    - function: main
      vars:
        - {name: lista, type: "ListaSimple<String>", ref: L}
        - {name: anterior, type: "Nodo", ref: N2}
  objects:
    - id: L
      type: "ListaSimple<String>"
      fields:
        - {name: cabeza, type: "Nodo", ref: N1}
        - {name: tamanio, type: int, value: 4}
    - id: N1
      type: "Nodo"
      fields:
        - {name: dato, type: T, value: "A"}
        - {name: siguiente, type: "Nodo", ref: N2}
    - id: N2
      type: "Nodo"
      fields:
        - {name: dato, type: T, value: "B"}
        - {name: siguiente, type: "Nodo", ref: N3}
    - id: N3
      type: "Nodo"
      fields:
        - {name: dato, type: T, value: "C"}
        - {name: siguiente, type: "Nodo", ref: N4}
    - id: N4
      type: "Nodo"
      fields:
        - {name: dato, type: T, value: "D"}
        - {name: siguiente, type: "Nodo", ref: null}
- type: object_heap
  title: "Después de insertarEn(2, X)"
  frames:
    - function: main
      vars:
        - {name: lista, type: "ListaSimple<String>", ref: L}
  objects:
    - id: L
      type: "ListaSimple<String>"
      fields:
        - {name: cabeza, type: "Nodo", ref: N1}
        - {name: tamanio, type: int, value: 5}
    - id: N1
      type: "Nodo"
      fields:
        - {name: dato, type: T, value: "A"}
        - {name: siguiente, type: "Nodo", ref: N2}
    - id: N2
      type: "Nodo"
      fields:
        - {name: dato, type: T, value: "B"}
        - {name: siguiente, type: "Nodo", ref: N3}
    - id: N3
      type: "Nodo"
      fields:
        - {name: dato, type: T, value: "X"}
        - {name: siguiente, type: "Nodo", ref: N4}
    - id: N4
      type: "Nodo"
      fields:
        - {name: dato, type: T, value: "C"}
        - {name: siguiente, type: "Nodo", ref: N5}
    - id: N5
      type: "Nodo"
      fields:
        - {name: dato, type: T, value: "D"}
        - {name: siguiente, type: "Nodo", ref: null}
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
  class ListaSimple<T> {
    + agregarAlInicio(T) : void
    + agregarAlFinal(T) : void
    + insertarEn(int, T) : void
    + obtener(int) : T
    + eliminarEn(int) : T
    + contiene(T) : boolean
    + tamanio() : int
    + estaVacia() : boolean
    + aListaJava() : List<T>
  }
}
```

## Requisitos

- `public void agregarAlInicio(T elemento)`
- `public void agregarAlFinal(T elemento)`
- `public void insertarEn(int indice, T elemento)`: inserta en `0 <= indice <= tamanio()`. Lanza `IndexOutOfBoundsException` si el índice es inválido.
- `public T obtener(int indice)`: devuelve el elemento en `0 <= indice < tamanio()`. Lanza `IndexOutOfBoundsException` si el índice es inválido.
- `public T eliminarEn(int indice)`: elimina y devuelve el elemento en `indice`. Lanza `IndexOutOfBoundsException` si el índice es inválido.
- `public boolean contiene(T elemento)`: usa `Objects.equals`.
- `public int tamanio()`
- `public boolean estaVacia()`
- `public java.util.List<T> aListaJava()`: devuelve una copia en `ArrayList<T>` respetando el orden.

Nota: `agregarAlInicio`, `agregarAlFinal` e `insertarEn` deben lanzar `IllegalArgumentException` si `elemento == null`.
