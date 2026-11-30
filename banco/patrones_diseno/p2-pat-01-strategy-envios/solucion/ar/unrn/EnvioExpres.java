package ar.unrn;

public class EnvioExpres implements EstrategiaEnvio {
    @Override
    public double calcularCosto(Paquete p) {
        return 250.0 + p.pesoKg() * 35.0 + p.distanciaKm() * 4.5;
    }
}
