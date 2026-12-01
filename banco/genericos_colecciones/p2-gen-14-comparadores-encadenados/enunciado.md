# Ordenador Genérico con Comparadores Encadenados

Implementá la clase utilitaria `OrdenadorGenerico` en `ar.unrn`.

## Requisitos
- `static <T> Comparator<T> encadenar(List<Comparator<T>> comparadores)`:
  - `comparadores != null`, no vacío y sin elementos nulos (`IllegalArgumentException`).
  - Combina los comparadores en orden usando desempate secuencial (`thenComparing`).
- `static <T> List<T> ordenar(Collection<T> elementos, Comparator<? super T> comparador)`:
  - `elementos != null`, `comparador != null` (`IllegalArgumentException`).
  - Retorna una **nueva** lista ordenada sin mutar la colección original.
- `static <T> List<T> topN(Collection<T> elementos, int n, Comparator<? super T> comparador)`:
  - `elementos != null`, `comparador != null`, `n >= 0` (`IllegalArgumentException`).
  - Retorna los primeros `Math.min(n, elementos.size())` elementos según `comparador`.
