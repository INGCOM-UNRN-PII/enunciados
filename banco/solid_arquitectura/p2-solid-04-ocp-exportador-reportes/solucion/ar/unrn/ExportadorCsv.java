package ar.unrn;

import java.util.Locale;

public class ExportadorCsv implements ExportadorReporte {
    @Override
    public String formato() { return "csv"; }

    @Override
    public String exportar(ReporteVentas reporte) {
        StringBuilder sb = new StringBuilder("concepto,monto");
        for (FilaReporte f : reporte.filas()) {
            sb.append("\n").append(f.concepto()).append(",")
              .append(String.format(Locale.US, "%.2f", f.monto()));
        }
        return sb.toString();
    }
}
