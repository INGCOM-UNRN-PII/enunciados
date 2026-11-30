package ar.unrn;
import java.util.List;
public abstract class ExportadorReporte {
    public final String exportar(List<RegistroReporte> registros) { throw new UnsupportedOperationException("Completar"); }
    protected abstract String cabecera();
    protected abstract String formatearFila(RegistroReporte r);
    protected abstract String pie(int cantidad);
}
