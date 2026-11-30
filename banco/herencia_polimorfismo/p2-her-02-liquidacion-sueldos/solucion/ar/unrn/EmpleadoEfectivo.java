package ar.unrn;

public class EmpleadoEfectivo extends Empleado {
    private final double sueldoBasico;
    private final int antiguedadAnios;

    public EmpleadoEfectivo(String legajo, String nombre, double sueldoBasico, int antiguedadAnios) {
        super(legajo, nombre);
        if (sueldoBasico <= 0 || antiguedadAnios < 0) throw new IllegalArgumentException("Datos inválidos");
        this.sueldoBasico = sueldoBasico;
        this.antiguedadAnios = antiguedadAnios;
    }

    @Override
    public double calcularSueldo() {
        return sueldoBasico * (1.0 + 0.02 * antiguedadAnios);
    }
}
