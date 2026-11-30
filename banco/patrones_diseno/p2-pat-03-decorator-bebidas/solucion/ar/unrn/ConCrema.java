package ar.unrn;
public class ConCrema extends DecoradorBebida {
    public ConCrema(Bebida base) { super(base); }
    @Override public String descripcion() { return base.descripcion() + ", con crema"; }
    @Override public double costo() { return base.costo() + 70.0; }
}
