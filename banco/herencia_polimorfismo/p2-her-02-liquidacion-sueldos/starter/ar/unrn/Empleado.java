package ar.unrn;

public abstract class Empleado {
    private final String legajo;
    private final String nombre;

    protected Empleado(String legajo, String nombre) {
        if (legajo == null || legajo.isBlank() || nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Legajo y nombre obligatorios");
        }
        this.legajo = legajo;
        this.nombre = nombre;
    }

    public String legajo() { return legajo; }
    public String nombre() { return nombre; }
    public abstract double calcularSueldo();
}
