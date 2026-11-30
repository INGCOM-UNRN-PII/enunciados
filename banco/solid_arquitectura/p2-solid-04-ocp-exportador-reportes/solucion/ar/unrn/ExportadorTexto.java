package ar.unrn;

import java.util.Locale;

public class ExportadorTexto implements ExportadorReporte {
    @Override
    public String formato() { return "txt"; }

    @Override
    public String exportar(ReporteVentas reporte) {
        StringBuilder sb = new StringBuilder(reporte.titulo());
        for (FilaReporte f : reporte.filas()) {
            sb.append("\n- ").append(f.concepto()).append(": ")
              .append(String.format(Locale.US, "%.2f", f.monto()));
        }
        sb.append("\nTotal: ").append(String.format(Locale.US, "%.2f", reporte.total()));
        return sb.toString();
    }
}
