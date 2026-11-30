package ar.unrn;
public class ConLeche extends DecoradorBebida {
    public ConLeche(Bebida base) { super(base); }
    @Override public String descripcion() { return base.descripcion() + ", con leche"; }
    @Override public double costo() { return base.costo() + 50.0; }
}
