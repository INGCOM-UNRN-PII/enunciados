package ar.unrn;

import java.util.Locale;
import java.util.stream.Collectors;

public class ExportadorJson implements ExportadorReporte {
    @Override
    public String formato() { return "json"; }

    @Override
    public String exportar(ReporteVentas reporte) {
        String filasJson = reporte.filas().stream()
                .map(f -> String.format(Locale.US,
                        "{\"concepto\":\"%s\",\"monto\":%.2f}", f.concepto(), f.monto()))
                .collect(Collectors.joining(","));
        return String.format(Locale.US,
                "{\"titulo\":\"%s\",\"total\":%.2f,\"filas\":[%s]}",
                reporte.titulo(), reporte.total(), filasJson);
    }
}
