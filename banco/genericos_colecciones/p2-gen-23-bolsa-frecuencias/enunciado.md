# Multiconjunto Genérico (`Bag<T>`)

Implementá `Bag<T>` en `ar.unrn` (que implemente `Iterable<T>`) para almacenar elementos con multiplicidad.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class Bag<T> {
    + agregar(T) : void
    + agregar(T, int) : void
    + quitar(T) : boolean
    + contar(T) : int
    + elementosUnicos() : Set<T>
    + masFrecuente() : Optional<T>
    + totalElementos() : int
    + iterator() : Iterator<T>
  }
}
interface Iterable #f4f4f4
Iterable <|.. Bag
```

## Requisitos
- `void agregar(T elemento)`: `elemento != null` (`IllegalArgumentException`). Equivalente a `agregar(elemento, 1)`.
- `void agregar(T elemento, int cantidad)`: `elemento != null`, `cantidad >= 1` (`IllegalArgumentException`).
- `boolean quitar(T elemento)`: si está presente, decrementa su frecuencia en `1` (eliminándolo si llega a `0`) y retorna `true`; si no está, retorna `false`.
- `int contar(T elemento)`: retorna la frecuencia (`0` si no está).
- `Set<T> elementosUnicos()`: retorna un `Set<T>` inmutable de los elementos distintos.
- `Optional<T> masFrecuente()`: retorna el elemento con mayor frecuencia, o `Optional.empty()` si está vacía.
- `int totalElementos()`: suma de todas las frecuencias.
- `Iterator<T> iterator()`: itera cada elemento tantas veces como su frecuencia.
