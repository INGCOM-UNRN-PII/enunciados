package ar.unrn;

public abstract class PlanSuscripcion {
    private final String nombre;
    private final double precioMensual;
    private final int maxPantallas;

    protected PlanSuscripcion(String nombre, double precioMensual, int maxPantallas) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Nombre inválido");
        }
        if (precioMensual < 0) {
            throw new IllegalArgumentException("Precio negativo");
        }
        if (maxPantallas < 1) {
            throw new IllegalArgumentException("Mínimo 1 pantalla");
        }
        this.nombre = nombre;
        this.precioMensual = precioMensual;
        this.maxPantallas = maxPantallas;
    }

    public String nombre() { return nombre; }
    public double precioMensual() { return precioMensual; }
    public int maxPantallas() { return maxPantallas; }

    public boolean permiteReproduccionSimultanea(int pantallasActivas) {
        return pantallasActivas >= 1 && pantallasActivas <= maxPantallas;
    }

    public abstract double calcularCostoAnual();
}
