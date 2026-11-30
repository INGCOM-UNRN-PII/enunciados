# Utilidades Genéricas de Listas

Implementá `UtilidadesLista` en `ar.unrn` con métodos estáticos genéricos que no muten la lista original:
- `<T> List<T> filtrar(List<T> lista, Predicate<? super T> predicado)`
- `<T, R> List<R> mapear(List<T> lista, Function<? super T, ? extends R> transformador)`
- `<T> List<T> sinDuplicadosPreservandoOrden(List<T> lista)`
