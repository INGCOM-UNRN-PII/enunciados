package ar.unrn;
import java.util.*;
public class RepositorioProductosMemoria implements LectorProductos, EscritorProductos {
    @Override public Optional<Producto> buscarPorCodigo(String codigo) { throw new UnsupportedOperationException("Completar"); }
    @Override public List<Producto> listarTodos() { throw new UnsupportedOperationException("Completar"); }
    @Override public void guardar(Producto producto) { throw new UnsupportedOperationException("Completar"); }
    @Override public boolean eliminar(String codigo) { throw new UnsupportedOperationException("Completar"); }
}
