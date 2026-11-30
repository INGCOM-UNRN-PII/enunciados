# Operaciones Genéricas de Conjuntos

Implementá `Conjuntos` en `ar.unrn` sin mutar los conjuntos recibidos, devolviendo `Set<T>` inmutables:
- `static <T> Set<T> union(Set<? extends T> a, Set<? extends T> b)`
- `static <T> Set<T> interseccion(Set<? extends T> a, Set<? extends T> b)`
- `static <T> Set<T> diferencia(Set<? extends T> a, Set<? extends T> b)` (`a - b`)
- `static <T> Set<T> diferenciaSimetrica(Set<? extends T> a, Set<? extends T> b)`
