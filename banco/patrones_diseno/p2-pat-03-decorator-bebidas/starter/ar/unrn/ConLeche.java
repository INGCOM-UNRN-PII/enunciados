package ar.unrn;
public class ConLeche extends DecoradorBebida {
    public ConLeche(Bebida base) { super(base); }
    @Override public String descripcion() { throw new UnsupportedOperationException("Completar"); }
    @Override public double costo() { throw new UnsupportedOperationException("Completar"); }
}
