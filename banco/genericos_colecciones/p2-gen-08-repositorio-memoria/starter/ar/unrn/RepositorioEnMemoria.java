package ar.unrn;
import java.util.List;
import java.util.Optional;

public class RepositorioEnMemoria<ID, T extends Identificable<ID>> implements Repositorio<ID, T> {
    @Override public void guardar(T entidad) { throw new UnsupportedOperationException("Completar"); }
    @Override public Optional<T> buscarPorId(ID id) { throw new UnsupportedOperationException("Completar"); }
    @Override public boolean eliminar(ID id) { throw new UnsupportedOperationException("Completar"); }
    @Override public List<T> listarTodos() { throw new UnsupportedOperationException("Completar"); }
}
