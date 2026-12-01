package ar.unrn;

public abstract class PlanSuscripcion {
    protected PlanSuscripcion(String nombre, double precioMensual, int maxPantallas) {
        throw new UnsupportedOperationException("Completar");
    }

    public String nombre() { throw new UnsupportedOperationException("Completar"); }
    public double precioMensual() { throw new UnsupportedOperationException("Completar"); }
    public int maxPantallas() { throw new UnsupportedOperationException("Completar"); }
    public boolean permiteReproduccionSimultanea(int pantallasActivas) { throw new UnsupportedOperationException("Completar"); }
    public abstract double calcularCostoAnual();
}
