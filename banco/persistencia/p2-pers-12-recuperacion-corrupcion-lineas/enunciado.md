# Lector tolerante a fallos con reporte de líneas corruptas

Implementá en el paquete `ar.unrn` un importador resiliente de movimientos bancarios en formato `fecha;concepto;monto` (ej. `2026-05-10;Sueldo;150000.50`):

- `public record Movimiento(LocalDate fecha, String concepto, double monto)`
- `public record ErrorLinea(int numeroLinea, String contenido, String motivo)`
- `public record ResultadoImportacion(List<Movimiento> validos, List<ErrorLinea> errores)`
- `ImportadorMovimientos`:
  - `public ResultadoImportacion importar(Path archivo)`: lee línea por línea (1-indexado para `numeroLinea`). Ignora líneas en blanco. Si una línea tiene cantidad incorrecta de campos, fecha inválida, concepto vacío o monto no numérico/no finito, registra un `ErrorLinea` y continúa con el resto. Si el archivo no existe, devuelve un `ResultadoImportacion` vacío.

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class ErrorLinea <<record>>
  class ImportadorMovimientos {
    + importar(Path) : ResultadoImportacion
  }
  class Movimiento <<record>>
  class ResultadoImportacion <<record>>
}
ImportadorMovimientos ..> ResultadoImportacion
```
