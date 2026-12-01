package ar.unrn;

public class PrecioMaximo implements Especificacion<Producto> {
    private final double maximo;
    public PrecioMaximo(double maximo) { this.maximo = maximo; }
    @Override public boolean cumple(Producto p) { return p.precio() <= maximo; }
}
