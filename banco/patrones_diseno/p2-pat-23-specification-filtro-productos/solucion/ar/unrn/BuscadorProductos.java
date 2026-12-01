package ar.unrn;

import java.util.List;

public class BuscadorProductos {
    public List<Producto> filtrar(List<Producto> productos, Especificacion<Producto> spec) {
        return productos.stream().filter(spec::cumple).toList();
    }
}
