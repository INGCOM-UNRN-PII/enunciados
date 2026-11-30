package ar.unrn;
import java.util.*;
public interface LectorProductos {
    Optional<Producto> buscarPorCodigo(String codigo);
    List<Producto> listarTodos();
}
