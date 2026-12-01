package ar.unrn;

public class ReembolsoPorcentual implements PoliticaReembolso {
    private final double porcentaje;

    public ReembolsoPorcentual(double porcentaje) {
        if (porcentaje < 0 || porcentaje > 1.0) throw new IllegalArgumentException("Porcentaje fuera de rango");
        this.porcentaje = porcentaje;
    }

    @Override
    public double calcularReembolso(double montoOriginal) {
        if (montoOriginal < 0) throw new IllegalArgumentException("Monto negativo");
        return montoOriginal * porcentaje;
    }
}
