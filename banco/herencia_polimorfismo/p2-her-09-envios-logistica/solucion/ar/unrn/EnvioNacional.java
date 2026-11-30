package ar.unrn;
public class EnvioNacional extends Envio {
    private final int distanciaKm;
    public EnvioNacional(double pesoKg, int distanciaKm) {
        super(pesoKg);
        if (distanciaKm <= 0) throw new IllegalArgumentException("Distancia positiva");
        this.distanciaKm = distanciaKm;
    }
    @Override public double calcularCosto() { return 2000.0 + pesoKg * 150.0 + distanciaKm * 5.0; }
    @Override public int diasEstimados() { return 1 + (distanciaKm / 500); }
}
