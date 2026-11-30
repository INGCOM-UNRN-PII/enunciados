package ar.unrn;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public class Catalogo {
    private final List<Producto> productos = new ArrayList<>();

    public void agregar(Producto p) {
        productos.add(Objects.requireNonNull(p));
    }

    public List<Producto> ordenadosPorCodigo() {
        return productos.stream().sorted().toList();
    }

    public List<Producto> ordenadosPorPrecioAscLuegoNombre() {
        return productos.stream()
                .sorted(Comparator.comparingDouble(Producto::precio).thenComparing(Producto::nombre))
                .toList();
    }
}
