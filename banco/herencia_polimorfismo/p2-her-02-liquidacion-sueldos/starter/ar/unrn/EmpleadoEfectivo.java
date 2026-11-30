package ar.unrn;

public class EmpleadoEfectivo extends Empleado {
    public EmpleadoEfectivo(String legajo, String nombre, double sueldoBasico, int antiguedadAnios) {
        super(legajo, nombre);
        throw new UnsupportedOperationException("Completar");
    }
    @Override public double calcularSueldo() { throw new UnsupportedOperationException("Completar"); }
}
