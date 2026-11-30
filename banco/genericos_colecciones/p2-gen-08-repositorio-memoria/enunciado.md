# Repositorio Genérico Acotado

Implementá `Identificable<ID>`, `Repositorio<ID, T extends Identificable<ID>>` y `RepositorioEnMemoria<ID, T extends Identificable<ID>>` en `ar.unrn`:
- `void guardar(T entidad)`
- `Optional<T> buscarPorId(ID id)`
- `boolean eliminar(ID id)`
- `List<T> listarTodos()`
