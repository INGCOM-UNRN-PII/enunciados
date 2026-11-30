package ar.unrn;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ServicioReportes {
    private final Map<String, ExportadorReporte> exportadores = new HashMap<>();

    public ServicioReportes(List<ExportadorReporte> lista) {
        if (lista == null) throw new IllegalArgumentException("Lista nula");
        for (ExportadorReporte e : lista) {
            exportadores.put(e.formato().toLowerCase(), e);
        }
    }

    public String exportar(ReporteVentas reporte, String formato) {
        if (reporte == null || formato == null) {
            throw new IllegalArgumentException("Reporte y formato requeridos");
        }
        ExportadorReporte exp = exportadores.get(formato.toLowerCase());
        if (exp == null) {
            throw new IllegalArgumentException("Formato no soportado: " + formato);
        }
        return exp.exportar(reporte);
    }
}
