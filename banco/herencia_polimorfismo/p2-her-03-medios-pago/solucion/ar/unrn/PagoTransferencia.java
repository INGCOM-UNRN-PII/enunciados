package ar.unrn;

public class PagoTransferencia implements MedioPago {
    private final double topeMaximo;

    public PagoTransferencia(double topeMaximo) {
        if (topeMaximo <= 0) throw new IllegalArgumentException("Tope debe ser positivo");
        this.topeMaximo = topeMaximo;
    }

    @Override
    public double calcularMontoFinal(double montoBase) {
        if (montoBase > topeMaximo) {
            throw new IllegalStateException("Monto supera el tope de transferencia");
        }
        return montoBase;
    }
}
