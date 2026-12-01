# Detección de ciclos en grafo dirigido

Implementá en el paquete `ar.unrn` la clase `DetectorCiclosDirigido<T>` que modele un grafo dirigido y determine si posee al menos un ciclo mediante DFS con tres estados (no visitado, en proceso, visitado).

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class DetectorCiclosDirigido<T> {
    + agregarVertice(T) : void
    + agregarArista(T, T) : void
    + tieneCiclo() : boolean
  }
}
```

## Requisitos

- `public void agregarVertice(T v)`
- `public void agregarArista(T origen, T destino)`: arista dirigida `origen -> destino`. Permite lazos (`origen.equals(destino)`), los cuales forman un ciclo. Lanza `IllegalArgumentException` si alguno es `null`.
- `public boolean tieneCiclo()`
