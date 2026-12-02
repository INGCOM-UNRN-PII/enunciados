# Verificador de grafo bipartito mediante 2-coloreo

Implementá en el paquete `ar.unrn` la clase `VerificadorBipartito` para un grafo no dirigido de `n` vértices (`0` a `n - 1`, posiblemente disconexo).

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```plantuml
:caption: Un ciclo par (0–1–2–3) se puede colorear con dos colores alternando: es bipartito. Si se agrega la arista 0–2, aparece un ciclo impar (0–1–2) y ya no hay 2-coloreo posible.
:name: algoritmo
@startdot
graph G {
  rankdir=LR;
  node [shape=circle, fontname="Helvetica", fontsize=12];
  edge [fontname="Helvetica", fontsize=10];
node [style=filled];
  0 [fillcolor="#9ec5fe"]; 2 [fillcolor="#9ec5fe"];
  1 [fillcolor="#ffd8a8"]; 3 [fillcolor="#ffd8a8"];
  0 -- 1; 1 -- 2; 2 -- 3; 3 -- 0;
  0 -- 2 [style=dashed, color=red, label="con esta arista, no"];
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
  class VerificadorBipartito {
    + <<create>> VerificadorBipartito(int)
    + agregarArista(int, int) : void
    + esBipartito() : boolean
  }
}
```

## Requisitos

- `public VerificadorBipartito(int vertices)`: si `vertices <= 0`, lanza `IllegalArgumentException`.
- `public void agregarArista(int u, int v)`: agrega arista no dirigida entre `u` y `v`. Valida rango `[0, vertices - 1]`.
- `public boolean esBipartito()`: devuelve `true` si el grafo admite un 2-coloreo válido (equivalente a no contener ciclos impares), o `false` en caso contrario.
