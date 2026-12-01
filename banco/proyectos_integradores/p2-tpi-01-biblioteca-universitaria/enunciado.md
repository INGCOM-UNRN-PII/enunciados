# Gestor de biblioteca universitaria con multas y exportación CSV

Implementá en el paquete `ar.unrn` un sistema de biblioteca universitaria compuesto por:

- `Libro(String isbn, String titulo, int copiasTotales)` (validando `isbn` y `titulo` no vacíos y `copiasTotales > 0`).
- `Prestamo(String isbn, String legajoSocio, LocalDate fechaPrestamo, LocalDate fechaVencimiento)` con método `boolean estaVencido(LocalDate fechaActual)`.
- `BibliotecaException extends RuntimeException`: excepción de dominio para errores de negocio (sin stock, préstamo duplicado o inexistente).
- `BibliotecaService`:
  - `void registrarLibro(Libro libro)`
  - `Prestamo prestar(String isbn, String legajoSocio, LocalDate fecha, int diasPlazo)`: descuenta copia disponible; si no hay copias o el socio ya tiene ese libro prestado activo, lanza `BibliotecaException`.
  - `double devolver(String isbn, String legajoSocio, LocalDate fechaDevolucion)`: restaura la copia y calcula multa de `$500.0` por cada día de atraso (`0.0` si devuelve en término).
  - `void exportarPrestamosActivosCsv(Path destino)`: escribe un archivo CSV con encabezado `isbn,legajo,fechaPrestamo,fechaVencimiento` y una línea por préstamo activo.

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class BibliotecaService {
    + registrarLibro(Libro) : void
    + prestar(String, String, LocalDate, int) : Prestamo
    + devolver(String, String, LocalDate) : double
    + exportarPrestamosActivosCsv(Path) : void
  }
  class Libro <<record>>
  class Prestamo <<record>> {
    + estaVencido(LocalDate) : boolean
  }
  class BibliotecaException <<exception>>
}
class RuntimeException #f4f4f4
RuntimeException <|-- BibliotecaException
BibliotecaService ..> Libro
BibliotecaService ..> Prestamo
```
