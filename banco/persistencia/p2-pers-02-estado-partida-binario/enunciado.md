# Guardado y recuperación de estado de partida con validación

Implementá en el paquete `ar.unrn`:

- `EstadoPartida` (`Serializable`): con `String jugador`, `int nivel`, `int puntaje`, `List<String> inventario` (copia defensiva inmutable). Valida `jugador` no vacío, `nivel >= 1`, `puntaje >= 0`.
- `PersistenciaException extends RuntimeException`.
- `GestorPartida`:
  - `public void guardarEstado(Path archivo, EstadoPartida estado)`
  - `public Optional<EstadoPartida> cargarEstado(Path archivo)`: retorna `Optional.empty()` si el archivo no existe. Lanza `PersistenciaException` si está corrupto o contiene otro tipo de objeto.
  - `public boolean eliminarGuardado(Path archivo)`: elimina si existe y devuelve `true`; `false` si no existía.
