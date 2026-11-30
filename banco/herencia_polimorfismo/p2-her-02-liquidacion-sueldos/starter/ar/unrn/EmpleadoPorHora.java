package ar.unrn;

public class EmpleadoPorHora extends Empleado {
    public EmpleadoPorHora(String legajo, String nombre, double valorHora, int horasTrabajadas) {
        super(legajo, nombre);
        throw new UnsupportedOperationException("Completar");
    }
    @Override public double calcularSueldo() { throw new UnsupportedOperationException("Completar"); }
}
