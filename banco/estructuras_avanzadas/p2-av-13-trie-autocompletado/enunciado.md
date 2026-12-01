# Trie (árbol de prefijos) con autocompletado

Implementá en el paquete `ar.unrn` la clase `Trie` que almacene palabras (cadenas no nulas y no vacías) y permita búsquedas exactas, eliminación y autocompletado ordenado lexicográficamente.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class Trie {
    + insertar(String) : void
    + contiene(String) : boolean
    + empiezaCon(String) : boolean
    + autocompletar(String) : List<String>
    + eliminar(String) : boolean
    + tamanio() : int
  }
}
```

## Requisitos

- `public void insertar(String palabra)`: si `palabra == null || palabra.isEmpty()`, lanza `IllegalArgumentException`.
- `public boolean contiene(String palabra)`: devuelve `true` si la palabra exacta está almacenada (`false` si es `null` o no está).
- `public boolean empiezaCon(String prefijo)`: devuelve `true` si existe al menos una palabra con ese prefijo (`false` si `prefijo == null`).
- `public List<String> autocompletar(String prefijo)`: devuelve una lista ordenada alfabéticamente con todas las palabras que comienzan con `prefijo`. Si `prefijo == null`, lanza `IllegalArgumentException`.
- `public boolean eliminar(String palabra)`: elimina la palabra si existía y devuelve `true`, o `false` si no existía.
- `public int tamanio()`: devuelve la cantidad de palabras distintas almacenadas.
