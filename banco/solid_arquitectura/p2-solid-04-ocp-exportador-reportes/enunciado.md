# OCP — Exportador de reportes en múltiples formatos

Implementá un sistema de exportación de reportes en `ar.unrn` abierto a nuevos formatos sin modificar `ServicioReportes`.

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
