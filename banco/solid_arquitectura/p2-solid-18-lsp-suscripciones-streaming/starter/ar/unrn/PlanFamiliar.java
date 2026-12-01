package ar.unrn;

public class PlanFamiliar extends PlanSuscripcion {
    public PlanFamiliar(double precioMensual, int maxPantallas) {
        super("Familiar", precioMensual, maxPantallas);
    }

    @Override
    public double calcularCostoAnual() {
        throw new UnsupportedOperationException("Completar");
    }
}
