package ar.unrn;

import java.util.List;
import java.util.Objects;

public class ServicioCatalogo {
    private final LectorProductos lector;

    public ServicioCatalogo(LectorProductos lector) {
        this.lector = Objects.requireNonNull(lector);
    }

    public List<Producto> disponiblesConStock() {
        return lector.listarTodos().stream().filter(p -> p.stock() > 0).toList();
    }

    public double valorTotalInventario() {
        return lector.listarTodos().stream().mapToDouble(p -> p.precio() * p.stock()).sum();
    }
}
