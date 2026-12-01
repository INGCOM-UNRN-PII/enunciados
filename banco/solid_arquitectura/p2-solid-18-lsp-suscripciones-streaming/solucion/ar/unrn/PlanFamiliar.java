package ar.unrn;

public class PlanFamiliar extends PlanSuscripcion {
    public PlanFamiliar(double precioMensual, int maxPantallas) {
        super("Familiar", precioMensual, maxPantallas);
        if (maxPantallas < 2) {
            throw new IllegalArgumentException("Plan familiar requiere al menos 2 pantallas");
        }
    }

    @Override
    public double calcularCostoAnual() {
        return precioMensual() * 12 * 0.85;
    }
}
