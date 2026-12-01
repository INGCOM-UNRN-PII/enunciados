package ar.unrn;

public class PlanBasico extends PlanSuscripcion {
    public PlanBasico(double precioMensual) {
        super("Básico", precioMensual, 1);
    }

    @Override
    public double calcularCostoAnual() {
        throw new UnsupportedOperationException("Completar");
    }
}
