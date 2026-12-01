# SOLID Integral — Refactorización completa de préstamos de biblioteca

Integrá los 5 principios SOLID en un sistema de préstamos de biblioteca en `ar.unrn`.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  interface EscritorCatalogo {
    + guardar(Libro) : void
  }
  interface LectorCatalogo {
    + buscarPorIsbn(String) : Optional<Libro>
  }
  interface PoliticaPrestamo {
    + diasPermitidos(String) : int
  }
  interface RelojBiblioteca {
    + hoy() : LocalDate
  }
  interface RepositorioPrestamos {
    + guardar(Prestamo) : void
    + listarPorSocio(String) : List<Prestamo>
  }
  class Libro <<record>>
  class PoliticaEstandar {
    + diasPermitidos(String) : int
  }
  class Prestamo <<record>>
  class RepositorioBibliotecaMemoria {
    + buscarPorIsbn(String) : Optional<Libro>
    + guardar(Libro) : void
    + guardar(Prestamo) : void
    + listarPorSocio(String) : List<Prestamo>
  }
  class ServicioPrestamos {
    + <<create>> ServicioPrestamos(LectorCatalogo, EscritorCatalogo, RepositorioPrestamos, PoliticaPrestamo, RelojBiblioteca)
    + prestar(String, String, String) : Prestamo
  }
}
EscritorCatalogo <|.. RepositorioBibliotecaMemoria
LectorCatalogo <|.. RepositorioBibliotecaMemoria
PoliticaPrestamo <|.. PoliticaEstandar
RepositorioPrestamos <|.. RepositorioBibliotecaMemoria
EscritorCatalogo ..> Libro
LectorCatalogo ..> Libro
RepositorioBibliotecaMemoria ..> Libro
RepositorioBibliotecaMemoria ..> Prestamo
RepositorioPrestamos ..> Prestamo
ServicioPrestamos ..> EscritorCatalogo
ServicioPrestamos ..> LectorCatalogo
ServicioPrestamos ..> PoliticaPrestamo
ServicioPrestamos ..> Prestamo
ServicioPrestamos ..> RelojBiblioteca
ServicioPrestamos ..> RepositorioPrestamos
```

## Especificación

1. `Libro` (record): `(String isbn, String titulo, boolean disponible)`.
2. `Prestamo` (record): `(String socio, String isbn, LocalDate fechaInicio, LocalDate fechaDevolucionEsperada)`.
3. `PoliticaPrestamo` (interfaz, OCP):
   - `int diasPermitidos(String tipoSocio)`: ej. `PoliticaEstandar` (`"DOCENTE"` -> 14 días, `"ESTUDIANTE"` -> 7 días; cualquier otro -> `IllegalArgumentException`).
4. `RelojBiblioteca` (interfaz, DIP):
   - `LocalDate hoy()`
5. `LectorCatalogo` y `EscritorCatalogo` (interfaces segregadas, ISP):
   - `LectorCatalogo`: `Optional<Libro> buscarPorIsbn(String isbn)`
   - `EscritorCatalogo`: `void guardar(Libro libro)`
6. `RepositorioPrestamos` (interfaz, DIP):
   - `void guardar(Prestamo prestamo)`
   - `List<Prestamo> listarPorSocio(String socio)`
7. `RepositorioBibliotecaMemoria` (implementa `LectorCatalogo`, `EscritorCatalogo`, `RepositorioPrestamos`).
8. `ServicioPrestamos` (clase, SRP + DIP):
   - Constructor `ServicioPrestamos(LectorCatalogo lector, EscritorCatalogo escritor, RepositorioPrestamos prestamos, PoliticaPrestamo politica, RelojBiblioteca reloj)`.
   - `Prestamo prestar(String socio, String tipoSocio, String isbn)`:
     - Busca el libro; si no existe o no está disponible, lanza `IllegalStateException`.
     - Calcula `dias = politica.diasPermitidos(tipoSocio)`.
     - Marca el libro como `disponible = false` y lo guarda.
     - Crea el `Prestamo` con `hoy` y `hoy.plusDays(dias)`, lo guarda y lo retorna.
