# Secuencia de Ventanas Deslizantes (`Iterable`)

Implementá `SecuenciaVentana<T>` en `ar.unrn` que implemente `Iterable<List<T>>` para recorrer una lista en ventanas deslizantes de tamaño `k` y paso `1`.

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
