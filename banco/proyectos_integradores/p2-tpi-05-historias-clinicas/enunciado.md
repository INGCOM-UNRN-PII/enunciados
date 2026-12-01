# Gestor de historias clínicas con persistencia en archivo

Implementá en el paquete `ar.unrn` un gestor de historias clínicas:

- `ConsultaMedica(LocalDate fecha, String profesional, String diagnostico)` (validando campos no nulos/vacíos y que no contengan `;`).
- `RepositorioClinico`:
  - `void registrarConsulta(String dniPaciente, ConsultaMedica consulta)`
  - `List<ConsultaMedica> historialDe(String dniPaciente)`: devuelve las consultas ordenadas de la más reciente a la más antigua.
  - `void guardarEnArchivo(Path archivo) throws IOException`: guarda cada registro en formato `dni;fecha;profesional;diagnostico`.
  - `static RepositorioClinico cargarDesdeArchivo(Path archivo) throws IOException`: reconstruye el repositorio desde el archivo.
