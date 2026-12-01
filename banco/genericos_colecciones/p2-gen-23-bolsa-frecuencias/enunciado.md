# Multiconjunto Genérico (`Bag<T>`)

Implementá `Bag<T>` en `ar.unrn` (que implemente `Iterable<T>`) para almacenar elementos con multiplicidad.

## Requisitos
- `void agregar(T elemento)`: `elemento != null` (`IllegalArgumentException`). Equivalente a `agregar(elemento, 1)`.
- `void agregar(T elemento, int cantidad)`: `elemento != null`, `cantidad >= 1` (`IllegalArgumentException`).
- `boolean quitar(T elemento)`: si está presente, decrementa su frecuencia en `1` (eliminándolo si llega a `0`) y retorna `true`; si no está, retorna `false`.
- `int contar(T elemento)`: retorna la frecuencia (`0` si no está).
- `Set<T> elementosUnicos()`: retorna un `Set<T>` inmutable de los elementos distintos.
- `Optional<T> masFrecuente()`: retorna el elemento con mayor frecuencia, o `Optional.empty()` si está vacía.
- `int totalElementos()`: suma de todas las frecuencias.
- `Iterator<T> iterator()`: itera cada elemento tantas veces como su frecuencia.
