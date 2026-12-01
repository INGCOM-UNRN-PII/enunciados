# Árbol N-ario Genérico

Implementá `NodoArbol<T>` y `ArbolNario<T>` en `ar.unrn`.

## Requisitos
- `NodoArbol<T>`:
  - `T valor()`, `List<NodoArbol<T>> hijos()` (retorna lista inmutable).
  - `NodoArbol<T> agregarHijo(T valor)`: `valor != null` (`IllegalArgumentException`), crea y retorna el nuevo nodo hijo.
- `ArbolNario<T>(T valorRaiz)`:
  - `valorRaiz != null` (`IllegalArgumentException`).
  - `NodoArbol<T> raiz()`.
  - `List<T> preorden()`: recorrido en preorden (raíz, luego hijos de izquierda a derecha).
  - `List<T> porNiveles()`: recorrido BFS por niveles.
  - `int altura()`: cantidad de nodos en el camino más largo desde la raíz hasta una hoja (un árbol con solo raíz tiene altura `1`).
  - `int cantidadNodos()`.
  - `Optional<NodoArbol<T>> buscar(Predicate<? super T> predicado)`: busca en BFS el primer nodo que cumpla el predicado.
