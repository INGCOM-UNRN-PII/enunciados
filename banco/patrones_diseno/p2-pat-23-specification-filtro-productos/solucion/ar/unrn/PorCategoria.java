package ar.unrn;

import java.util.Objects;

public class PorCategoria implements Especificacion<Producto> {
    private final String categoria;
    public PorCategoria(String categoria) { this.categoria = Objects.requireNonNull(categoria); }
    @Override public boolean cumple(Producto p) { return categoria.equals(p.categoria()); }
}
