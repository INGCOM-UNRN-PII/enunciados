# Detección de ciclos en grafo dirigido

Implementá en el paquete `ar.unrn` la clase `DetectorCiclosDirigido<T>` que modele un grafo dirigido y determine si posee al menos un ciclo mediante DFS con tres estados (no visitado, en proceso, visitado).

## Requisitos

- `public void agregarVertice(T v)`
- `public void agregarArista(T origen, T destino)`: arista dirigida `origen -> destino`. Permite lazos (`origen.equals(destino)`), los cuales forman un ciclo. Lanza `IllegalArgumentException` si alguno es `null`.
- `public boolean tieneCiclo()`
