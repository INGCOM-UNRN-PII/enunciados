package ar.unrn;

import java.util.ArrayList;
import java.util.List;

public abstract class ExportadorReporte {
    public final String exportar(List<RegistroReporte> registros) {
        if (registros == null) throw new IllegalArgumentException("Registros nulos");
        List<String> lineas = new ArrayList<>();
        lineas.add(cabecera());
        for (RegistroReporte r : registros) {
            lineas.add(formatearFila(r));
        }
        lineas.add(pie(registros.size()));
        return String.join("\n", lineas);
    }

    protected abstract String cabecera();
    protected abstract String formatearFila(RegistroReporte r);
    protected abstract String pie(int cantidad);
}
