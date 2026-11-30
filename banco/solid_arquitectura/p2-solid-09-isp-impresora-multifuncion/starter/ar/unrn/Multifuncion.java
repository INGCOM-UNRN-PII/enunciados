package ar.unrn;
import java.util.List;
public class Multifuncion implements Imprimible, Escaneable, EnviableFax {
    @Override public String imprimir(String documento) { throw new UnsupportedOperationException("Completar"); }
    @Override public String escanear(String origen) { throw new UnsupportedOperationException("Completar"); }
    @Override public void enviarFax(String numeroDestino, String contenido) { throw new UnsupportedOperationException("Completar"); }
    public List<String> faxesEnviados() { throw new UnsupportedOperationException("Completar"); }
}
