package ar.unrn;
public class EnvioLocal extends Envio {
    public EnvioLocal(double pesoKg) { super(pesoKg); }
    @Override public double calcularCosto() { throw new UnsupportedOperationException("Completar"); }
    @Override public int diasEstimados() { throw new UnsupportedOperationException("Completar"); }
}
