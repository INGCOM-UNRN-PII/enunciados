package ar.unrn;

import java.util.*;

public class RepositorioProductosMemoria implements LectorProductos, EscritorProductos {
    private final Map<String, Producto> datos = new LinkedHashMap<>();

    @Override
    public Optional<Producto> buscarPorCodigo(String codigo) {
        if (codigo == null) return Optional.empty();
        return Optional.ofNullable(datos.get(codigo));
    }

    @Override
    public List<Producto> listarTodos() {
        return List.copyOf(datos.values());
    }

    @Override
    public void guardar(Producto producto) {
        if (producto == null) throw new IllegalArgumentException("Producto nulo");
        datos.put(producto.codigo(), producto);
    }

    @Override
    public boolean eliminar(String codigo) {
        return codigo != null && datos.remove(codigo) != null;
    }
}
