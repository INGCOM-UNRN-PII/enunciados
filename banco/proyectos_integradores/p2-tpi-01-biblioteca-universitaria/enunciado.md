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
