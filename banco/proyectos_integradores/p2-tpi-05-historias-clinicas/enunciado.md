# Gestor de historias clínicas con persistencia en archivo

Implementá en el paquete `ar.unrn` un gestor de historias clínicas:

- `ConsultaMedica(LocalDate fecha, String profesional, String diagnostico)` (validando campos no nulos/vacíos y que no contengan `;`).
- `RepositorioClinico`:
  - `void registrarConsulta(String dniPaciente, ConsultaMedica consulta)`
  - `List<ConsultaMedica> historialDe(String dniPaciente)`: devuelve las consultas ordenadas de la más reciente a la más antigua.
  - `void guardarEnArchivo(Path archivo) throws IOException`: guarda cada registro en formato `dni;fecha;profesional;diagnostico`.
  - `static RepositorioClinico cargarDesdeArchivo(Path archivo) throws IOException`: reconstruye el repositorio desde el archivo.

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class ConsultaMedica <<record>>
  class RepositorioClinico {
    + registrarConsulta(String, ConsultaMedica) : void
    + historialDe(String) : List<ConsultaMedica>
    + guardarEnArchivo(Path) : void
    + {static} cargarDesdeArchivo(Path) : RepositorioClinico
  }
}
RepositorioClinico ..> ConsultaMedica
```
