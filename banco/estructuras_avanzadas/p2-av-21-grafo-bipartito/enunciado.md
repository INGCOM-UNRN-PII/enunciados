# Verificador de grafo bipartito mediante 2-coloreo

Implementá en el paquete `ar.unrn` la clase `VerificadorBipartito` para un grafo no dirigido de `n` vértices (`0` a `n - 1`, posiblemente disconexo).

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
