# OCP — Exportador de reportes en múltiples formatos

Implementá un sistema de exportación de reportes en `ar.unrn` abierto a nuevos formatos sin modificar `ServicioReportes`.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  interface ExportadorReporte {
    + formato() : String
    + exportar(ReporteVentas) : String
  }
  class ExportadorCsv {
    + formato() : String
    + exportar(ReporteVentas) : String
  }
  class ExportadorJson {
    + formato() : String
    + exportar(ReporteVentas) : String
  }
  class ExportadorTexto {
    + formato() : String
    + exportar(ReporteVentas) : String
  }
  class FilaReporte <<record>>
  class ReporteVentas {
    + <<create>> ReporteVentas(String, List<FilaReporte>)
    + titulo() : String
    + filas() : List<FilaReporte>
    + total() : double
  }
  class ServicioReportes {
    + <<create>> ServicioReportes(List<ExportadorReporte>)
    + exportar(ReporteVentas, String) : String
  }
}
ExportadorReporte <|.. ExportadorCsv
ExportadorReporte <|.. ExportadorJson
ExportadorReporte <|.. ExportadorTexto
ExportadorCsv ..> ReporteVentas
ExportadorJson ..> ReporteVentas
ExportadorReporte ..> ReporteVentas
ExportadorTexto ..> ReporteVentas
ReporteVentas ..> FilaReporte
ServicioReportes ..> ExportadorReporte
ServicioReportes ..> ReporteVentas
```

## Especificación

1. `FilaReporte` (record o clase): `(String concepto, double monto)`.
2. `ReporteVentas` (clase):
   - Constructor `ReporteVentas(String titulo, List<FilaReporte> filas)` (titulo no blanco, filas no nulo).
   - `String titulo()`, `List<FilaReporte> filas()`, `double total()`.
3. `ExportadorReporte` (interfaz):
   - `String formato()` (ej. `"csv"`, `"json"`, `"txt"`).
   - `String exportar(ReporteVentas reporte)`.
4. Implementaciones:
   - `ExportadorCsv`: primera línea `concepto,monto` y luego cada fila `<concepto>,<monto:.2f>` (con `Locale.US`), separadas por `
`.
   - `ExportadorTexto`: primera línea `<titulo>`, luego `- <concepto>: <monto:.2f>`, y al final `Total: <total:.2f>`.
   - `ExportadorJson`: `{"titulo":"<titulo>","total":<total:.2f>,"filas":[{"concepto":"<c>","monto":<m:.2f>},...]}`.
5. `ServicioReportes` (clase):
   - Constructor `ServicioReportes(List<ExportadorReporte> exportadores)`: indexa por `formato().toLowerCase()`.
   - `String exportar(ReporteVentas reporte, String formato)`: busca el exportador (case-insensitive) y delega; si no existe, lanza `IllegalArgumentException`.
