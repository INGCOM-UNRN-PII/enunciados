package ar.unrn;
public class ConChocolate extends DecoradorBebida {
    public ConChocolate(Bebida base) { super(base); }
    @Override public String descripcion() { return base.descripcion() + ", con chocolate"; }
    @Override public double costo() { return base.costo() + 80.0; }
}
