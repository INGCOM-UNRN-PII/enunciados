# Repositorio Genérico Acotado

Implementá `Identificable<ID>`, `Repositorio<ID, T extends Identificable<ID>>` y `RepositorioEnMemoria<ID, T extends Identificable<ID>>` en `ar.unrn`:
- `void guardar(T entidad)`
- `Optional<T> buscarPorId(ID id)`
- `boolean eliminar(ID id)`
- `List<T> listarTodos()`

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  interface Identificable<ID> {
    + id() : ID
  }
  interface Repositorio<ID,  T extends Identificable<ID>> {
    + guardar(T) : void
    + buscarPorId(ID) : Optional<T>
    + eliminar(ID) : boolean
    + listarTodos() : List<T>
  }
  class RepositorioEnMemoria<ID,  T extends Identificable<ID>> {
    + guardar(T) : void
    + buscarPorId(ID) : Optional<T>
    + eliminar(ID) : boolean
    + listarTodos() : List<T>
  }
}
Repositorio <|.. RepositorioEnMemoria
```
