# Repositorio CSV de estudiantes con validación de formato

Implementá en el paquete `ar.unrn`:

- `public record Estudiante(String legajo, String nombre, double promedio)`: valida `legajo` y `nombre` no vacíos (ni con comas) y `0.0 <= promedio <= 10.0`.
- `PersistenciaException extends RuntimeException`.
- `RepositorioEstudiantesCSV`:
  - `public void guardarTodos(Path archivo, List<Estudiante> estudiantes)`: escribe en UTF-8 con encabezado `legajo,nombre,promedio` y una línea por estudiante (usando `Locale.US` para el punto decimal).
  - `public List<Estudiante> cargarTodos(Path archivo)`: si el archivo no existe, devuelve lista vacía. Si existe, valida el encabezado `legajo,nombre,promedio`, ignora líneas en blanco, y parsea cada fila. Ante cualquier error de formato o dato inválido, lanza `PersistenciaException`.
  - `public Optional<Estudiante> buscarPorLegajo(Path archivo, String legajo)`
