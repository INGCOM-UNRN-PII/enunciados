package ar.unrn;
import java.util.List;
import java.util.Optional;

public interface Repositorio<ID, T extends Identificable<ID>> {
    void guardar(T entidad);
    Optional<T> buscarPorId(ID id);
    boolean eliminar(ID id);
    List<T> listarTodos();
}
