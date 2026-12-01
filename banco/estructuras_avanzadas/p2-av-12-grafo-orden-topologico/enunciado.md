# Ordenamiento topológico de dependencias (Kahn)

Implementá en el paquete `ar.unrn` la clase `OrdenTopologico<T>` utilizando el algoritmo de Kahn (grados de entrada y cola).

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class OrdenTopologico<T> {
    + agregarVertice(T) : void
    + agregarDependencia(T, T) : void
    + ordenar() : List<T>
  }
}
```

## Requisitos

- `public void agregarVertice(T v)`
- `public void agregarDependencia(T requisito, T dependiente)`: agrega la arista dirigida `requisito -> dependiente` (es decir, `requisito` debe aparecer antes que `dependiente` en el orden). Lanza `IllegalArgumentException` si alguno es `null`.
- `public java.util.List<T> ordenar()`: devuelve una lista con un ordenamiento topológico válido de todos los vértices. Si el grafo contiene algún ciclo, lanza `IllegalStateException`.
