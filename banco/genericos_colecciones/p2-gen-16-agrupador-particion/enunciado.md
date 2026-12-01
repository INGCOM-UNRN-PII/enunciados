# Agrupación y Partición Genérica

Implementá `ColeccionesUtil` en `ar.unrn` con operaciones genéricas de agrupación, partición y reducción por clave.

## Requisitos
- `static <T, K> Map<K, List<T>> agruparPor(Collection<T> elementos, Function<? super T, ? extends K> clasificador)`:
  - Agrupa los elementos en un `Map` donde cada clave tiene la lista de elementos correspondientes en orden de aparición.
- `static <T> Map<Boolean, List<T>> particionar(Collection<T> elementos, Predicate<? super T> predicado)`:
  - Siempre contiene ambas claves `Boolean.TRUE` y `Boolean.FALSE` (con lista vacía si no hubo coincidencias).
- `static <T, K, V> Map<K, V> reducirPorClave(Collection<T> elementos, Function<? super T, ? extends K> extractorClave, V identidad, BiFunction<V, ? super T, V> acumulador)`:
  - Para cada clave, parte de `identidad` y aplica `acumulador.apply(actual, elemento)`.
- Todos los parámetros nulos lanzan `IllegalArgumentException`.
