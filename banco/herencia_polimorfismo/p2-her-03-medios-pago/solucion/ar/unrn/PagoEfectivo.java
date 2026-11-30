package ar.unrn;

public class PagoEfectivo implements MedioPago {
    @Override
    public double calcularMontoFinal(double montoBase) {
        return montoBase * 0.90;
    }
}
