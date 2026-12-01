# Guardado y recuperación de estado de partida con validación

Implementá en el paquete `ar.unrn`:

- `EstadoPartida` (`Serializable`): con `String jugador`, `int nivel`, `int puntaje`, `List<String> inventario` (copia defensiva inmutable). Valida `jugador` no vacío, `nivel >= 1`, `puntaje >= 0`.
- `PersistenciaException extends RuntimeException`.
- `GestorPartida`:
  - `public void guardarEstado(Path archivo, EstadoPartida estado)`
  - `public Optional<EstadoPartida> cargarEstado(Path archivo)`: retorna `Optional.empty()` si el archivo no existe. Lanza `PersistenciaException` si está corrupto o contiene otro tipo de objeto.
  - `public boolean eliminarGuardado(Path archivo)`: elimina si existe y devuelve `true`; `false` si no existía.

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class EstadoPartida {
    + <<create>> EstadoPartida(String, int, int, List<String>)
    + getJugador() : String
    + getNivel() : int
    + getPuntaje() : int
    + getInventario() : List<String>
  }
  class GestorPartida {
    + guardarEstado(Path, EstadoPartida) : void
    + cargarEstado(Path) : Optional<EstadoPartida>
    + eliminarGuardado(Path) : boolean
  }
  class PersistenciaException <<exception>>
}
class RuntimeException #f4f4f4
interface Serializable #f4f4f4
RuntimeException <|-- PersistenciaException
Serializable <|.. EstadoPartida
GestorPartida ..> EstadoPartida
```
