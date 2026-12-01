# Paginador Genérico de Listas

Implementá `Pagina<T>` (inmutable) y `Paginador<T>` en `ar.unrn`.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class Pagina<T> {
    + <<create>> Pagina(List<T>, int, int, int, int)
    + <<create>> Pagina()
    + <<create>> Pagina()
    + contenido() : List<T>
    + numeroPagina() : int
    + tamanioPagina() : int
    + totalElementos() : int
    + totalPaginas() : int
    + tieneSiguiente() : boolean
    + tieneAnterior() : boolean
  }
  class Paginador<T> {
    + <<create>> Paginador(List<T>, int)
    + totalPaginas() : int
    + obtenerPagina(int) : Pagina<T>
  }
}
Paginador ..> Pagina
```

## Requisitos
- `Pagina<T>`:
  - `List<T> contenido()` (inmutable), `int numeroPagina()` (0-based), `int tamanioPagina()`, `int totalElementos()`, `int totalPaginas()`.
  - `boolean tieneSiguiente()`, `boolean tieneAnterior()`.
- `Paginador<T>(List<T> elementos, int tamanioPagina)`:
  - `elementos != null`, `tamanioPagina >= 1` (`IllegalArgumentException`). Guarda copia defensiva.
  - `int totalPaginas()`: `0` si `elementos.isEmpty()`, si no `Math.ceilDiv(elementos.size(), tamanioPagina)` (o `(size + tam - 1) / tam`).
  - `Pagina<T> obtenerPagina(int numeroPagina)`:
    - Si `elementos.isEmpty()` y `numeroPagina == 0`, retorna página vacía con `totalPaginas = 0`.
    - Si `numeroPagina < 0` o (`!elementos.isEmpty() && numeroPagina >= totalPaginas()`), o (`elementos.isEmpty() && numeroPagina != 0`), lanzá `IllegalArgumentException`.
