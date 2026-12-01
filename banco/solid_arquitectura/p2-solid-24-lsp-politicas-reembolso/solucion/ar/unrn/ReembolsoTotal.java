package ar.unrn;

public class ReembolsoTotal implements PoliticaReembolso {
    @Override
    public double calcularReembolso(double montoOriginal) {
        if (montoOriginal < 0) throw new IllegalArgumentException("Monto negativo");
        return montoOriginal;
    }
}
