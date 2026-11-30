package ar.unrn;

public class PagoTarjetaCredito implements MedioPago {
    private final int cuotas;

    public PagoTarjetaCredito(int cuotas) {
        if (cuotas < 1 || cuotas > 6) {
            throw new IllegalArgumentException("Cuotas permitidas entre 1 y 6");
        }
        this.cuotas = cuotas;
    }

    @Override
    public double calcularMontoFinal(double montoBase) {
        return cuotas == 1 ? montoBase : montoBase * 1.15;
    }
}
