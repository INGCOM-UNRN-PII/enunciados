package ar.unrn;
public class ConChocolate extends DecoradorBebida {
    public ConChocolate(Bebida base) { super(base); }
    @Override public String descripcion() { throw new UnsupportedOperationException("Completar"); }
    @Override public double costo() { throw new UnsupportedOperationException("Completar"); }
}
