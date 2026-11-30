package ar.unrn;

public interface ExportadorReporte {
    String formato();
    String exportar(ReporteVentas reporte);
}
