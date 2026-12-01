# Repositorio CRUD de tareas persistente en archivo

Implementá en el paquete `ar.unrn`:

- `public record Tarea(long id, String descripcion, boolean completada)`
- `RepositorioTareasArchivo`:
  - `public RepositorioTareasArchivo(Path archivo)`: persiste las tareas en texto plano y mantiene IDs autoincrementales que no se reutilizan al eliminar ni al reabrir el repositorio.
  - `public Tarea crear(String descripcion)`: crea una nueva tarea con `completada = false` y la persiste. Lanza `IllegalArgumentException` si `descripcion` es nula o en blanco.
  - `public List<Tarea> listar()`
  - `public Optional<Tarea> buscarPorId(long id)`
  - `public boolean marcarCompletada(long id)`: marca como completada y persiste. Devuelve `false` si no existe.
  - `public boolean eliminar(long id)`: elimina y persiste. Devuelve `false` si no existe.

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class RepositorioTareasArchivo {
    + <<create>> RepositorioTareasArchivo(Path)
    + crear(String) : Tarea
    + listar() : List<Tarea>
    + buscarPorId(long) : Optional<Tarea>
    + marcarCompletada(long) : boolean
    + eliminar(long) : boolean
  }
  class Tarea <<record>>
}
RepositorioTareasArchivo ..> Tarea
```
