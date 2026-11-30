package ar.unrn;
public class CafeSimple implements Bebida {
    @Override public String descripcion() { return "Café simple"; }
    @Override public double costo() { return 200.0; }
}
