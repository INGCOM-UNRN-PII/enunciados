package ar.unrn;

import java.util.Objects;

public class ServicioInventario {
    private final LectorProductos lector;
    private final EscritorProductos escritor;

    public ServicioInventario(LectorProductos lector, EscritorProductos escritor) {
        this.lector = Objects.requireNonNull(lector);
        this.escritor = Objects.requireNonNull(escritor);
    }

    public void reponerStock(String codigo, int cantidad) {
        if (cantidad <= 0) throw new IllegalArgumentException("Cantidad positiva requerida");
        Producto actual = lector.buscarPorCodigo(codigo)
                .orElseThrow(() -> new IllegalStateException("Producto inexistente: " + codigo));
        escritor.guardar(new Producto(actual.codigo(), actual.nombre(), actual.precio(), actual.stock() + cantidad));
    }
}
