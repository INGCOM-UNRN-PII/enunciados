package ar.unrn;
import java.util.List;
public class Carpeta implements ElementoSistema {
    public Carpeta(String nombre) { throw new UnsupportedOperationException("Completar"); }
    public void agregar(ElementoSistema elemento) { throw new UnsupportedOperationException("Completar"); }
    public List<ElementoSistema> hijos() { throw new UnsupportedOperationException("Completar"); }
    @Override public String nombre() { throw new UnsupportedOperationException("Completar"); }
    @Override public long tamanioBytes() { throw new UnsupportedOperationException("Completar"); }
    @Override public int cantidadArchivos() { throw new UnsupportedOperationException("Completar"); }
}
