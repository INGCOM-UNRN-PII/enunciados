package ar.unrn;

public class EmpleadoComisionista extends Empleado {
    public EmpleadoComisionista(String legajo, String nombre, double sueldoBase, double ventasTotales, double porcentajeComision) {
        super(legajo, nombre);
        throw new UnsupportedOperationException("Completar");
    }
    @Override public double calcularSueldo() { throw new UnsupportedOperationException("Completar"); }
}
