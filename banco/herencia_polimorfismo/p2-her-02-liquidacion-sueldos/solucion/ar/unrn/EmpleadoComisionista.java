package ar.unrn;

public class EmpleadoComisionista extends Empleado {
    private final double sueldoBase;
    private final double ventasTotales;
    private final double porcentajeComision;

    public EmpleadoComisionista(String legajo, String nombre, double sueldoBase, double ventasTotales, double porcentajeComision) {
        super(legajo, nombre);
        if (sueldoBase < 0 || ventasTotales < 0 || porcentajeComision < 0) throw new IllegalArgumentException("Datos inválidos");
        this.sueldoBase = sueldoBase;
        this.ventasTotales = ventasTotales;
        this.porcentajeComision = porcentajeComision;
    }

    @Override
    public double calcularSueldo() {
        return sueldoBase + ventasTotales * (porcentajeComision / 100.0);
    }
}
