# Trie (árbol de prefijos) con autocompletado

Implementá en el paquete `ar.unrn` la clase `Trie` que almacene palabras (cadenas no nulas y no vacías) y permita búsquedas exactas, eliminación y autocompletado ordenado lexicográficamente.

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```plantuml
:caption: El trie de casa, caso, cama y sol: cada arista es una letra y los nodos con doble círculo marcan el fin de una palabra. `autocompletar("cas")` baja por c → a → s y junta lo que cuelga: [casa, caso].
:name: algoritmo
@startdot
graph G {
  rankdir=LR;
  node [shape=circle, fontname="Helvetica", fontsize=12];
  edge [fontname="Helvetica", fontsize=10];
rankdir=TB;
  node [shape=circle, label=""];
  r [label="raíz", shape=box];
  c1; a1; s1; a2 [shape=doublecircle]; o1 [shape=doublecircle]; m1; a3 [shape=doublecircle];
  s2; o2; l1 [shape=doublecircle];
  r -- c1 [label="c"]; c1 -- a1 [label="a"]; a1 -- s1 [label="s"]; s1 -- a2 [label="a"]; s1 -- o1 [label="o"];
  a1 -- m1 [label="m"]; m1 -- a3 [label="a"];
  r -- s2 [label="s"]; s2 -- o2 [label="o"]; o2 -- l1 [label="l"];
}
@enddot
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
