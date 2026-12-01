# Lista simplemente enlazada genérica

Implementá en el paquete `ar.unrn` la clase `ListaSimple<T>` usando nodos propios simplemente enlazados (sin delegar en `ArrayList` ni `LinkedList` para el almacenamiento interno).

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
