package ar.unrn;
import java.util.List;
public abstract class ImportadorDatos<T> {
    public final List<T> importar(List<String> lineas) { throw new UnsupportedOperationException("Completar"); }
    protected abstract boolean validarLinea(String linea);
    protected abstract T parsearLinea(String linea);
}
