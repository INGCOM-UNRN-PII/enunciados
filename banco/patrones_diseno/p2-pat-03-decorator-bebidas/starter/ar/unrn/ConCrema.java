package ar.unrn;
public class ConCrema extends DecoradorBebida {
    public ConCrema(Bebida base) { super(base); }
    @Override public String descripcion() { throw new UnsupportedOperationException("Completar"); }
    @Override public double costo() { throw new UnsupportedOperationException("Completar"); }
}
