# Secuencia de Ventanas Deslizantes (`Iterable`)

Implementá `SecuenciaVentana<T>` en `ar.unrn` que implemente `Iterable<List<T>>` para recorrer una lista en ventanas deslizantes de tamaño `k` y paso `1`.

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: Ventanas de tamaño 3 y paso 1 sobre una lista de 5: hay `5 − 3 + 1 = 3` ventanas; la resaltada es la segunda, [B, C, D].
- type: array
  title: "elementos, con la segunda ventana"
  values: ["A", "B", "C", "D", "E"]
  range: {start: 1, stop: 4, label: "next() #2"}
- type: trace_table
  title: "Lo que devuelve cada next()"
  operationHeader: next()
  operations: ["1", "2", "3"]
  columns: ["ventana", "hasNext() después"]
  rows: [["[A, B, C]", "true"], ["[B, C, D]", "true"], ["[C, D, E]", "false"]]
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
  class SecuenciaVentana<T> {
    + <<create>> SecuenciaVentana(List<T>, int)
    + iterator() : Iterator<List<T>>
  }
}
interface Iterable #f4f4f4
Iterable <|.. SecuenciaVentana
```

## Requisitos
- Constructor `SecuenciaVentana(List<T> elementos, int tamanioVentana)`:
  - `elementos != null`, `tamanioVentana >= 1` (`IllegalArgumentException`).
  - Guarda copia defensiva de `elementos`.
- `Iterator<List<T>> iterator()`:
  - Si `tamanioVentana > elementos.size()`, no produce ninguna ventana (`hasNext() == false`).
  - Cada llamada a `next()` retorna una lista inmutable con los `tamanioVentana` elementos de la ventana actual.
  - Si se llama a `next()` cuando `!hasNext()`, lanzá `NoSuchElementException`.
- Ejemplo: `[1, 2, 3, 4]` con ventana `2` produce `[1, 2]`, `[2, 3]`, `[3, 4]`.
