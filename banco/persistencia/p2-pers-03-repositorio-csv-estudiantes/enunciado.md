# Repositorio CSV de estudiantes con validación de formato

Implementá en el paquete `ar.unrn`:

- `public record Estudiante(String legajo, String nombre, double promedio)`: valida `legajo` y `nombre` no vacíos (ni con comas) y `0.0 <= promedio <= 10.0`.
- `PersistenciaException extends RuntimeException`.
- `RepositorioEstudiantesCSV`:
  - `public void guardarTodos(Path archivo, List<Estudiante> estudiantes)`: escribe en UTF-8 con encabezado `legajo,nombre,promedio` y una línea por estudiante (usando `Locale.US` para el punto decimal).
  - `public List<Estudiante> cargarTodos(Path archivo)`: si el archivo no existe, devuelve lista vacía. Si existe, valida el encabezado `legajo,nombre,promedio`, ignora líneas en blanco, y parsea cada fila. Ante cualquier error de formato o dato inválido, lanza `PersistenciaException`.
  - `public Optional<Estudiante> buscarPorLegajo(Path archivo, String legajo)`

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class Estudiante <<record>>
  class RepositorioEstudiantesCSV {
    + guardarTodos(Path, List<Estudiante>) : void
    + cargarTodos(Path) : List<Estudiante>
    + buscarPorLegajo(Path, String) : Optional<Estudiante>
  }
  class PersistenciaException <<exception>>
}
class RuntimeException #f4f4f4
RuntimeException <|-- PersistenciaException
RepositorioEstudiantesCSV ..> Estudiante
```
