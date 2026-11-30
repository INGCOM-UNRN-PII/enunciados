package ar.unrn;
public class EnvioLocal extends Envio {
    public EnvioLocal(double pesoKg) { super(pesoKg); }
    @Override public double calcularCosto() { return 1000.0 + pesoKg * 100.0; }
    @Override public int diasEstimados() { return 1; }
}
