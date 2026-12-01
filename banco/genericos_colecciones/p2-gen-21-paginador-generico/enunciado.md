# Paginador Genérico de Listas

Implementá `Pagina<T>` (inmutable) y `Paginador<T>` en `ar.unrn`.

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
