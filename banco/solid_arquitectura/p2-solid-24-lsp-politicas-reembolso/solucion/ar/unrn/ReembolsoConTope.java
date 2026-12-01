package ar.unrn;

public class ReembolsoConTope implements PoliticaReembolso {
    private final double topeMaximo;

    public ReembolsoConTope(double topeMaximo) {
        if (topeMaximo < 0) throw new IllegalArgumentException("Tope negativo");
        this.topeMaximo = topeMaximo;
    }

    @Override
    public double calcularReembolso(double montoOriginal) {
        if (montoOriginal < 0) throw new IllegalArgumentException("Monto negativo");
        return Math.min(montoOriginal, topeMaximo);
    }
}
