package ar.unrn;

public class EnvioEstandar implements EstrategiaEnvio {
    @Override
    public double calcularCosto(Paquete p) {
        return 100.0 + p.pesoKg() * 20.0 + p.distanciaKm() * 2.0;
    }
}
