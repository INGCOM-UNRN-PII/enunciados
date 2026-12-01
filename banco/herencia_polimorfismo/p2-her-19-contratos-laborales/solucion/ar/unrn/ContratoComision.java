package ar.unrn;

public class ContratoComision extends ContratoLaboral {
    private final long baseCentavos;
    private final int porcentajeComision;

    public ContratoComision(String empleado, String legajo, long baseCentavos, int porcentajeComision) {
        super(empleado, legajo);
        if (baseCentavos < 0 || porcentajeComision < 1 || porcentajeComision > 100) {
            throw new IllegalArgumentException("Base >= 0 y porcentaje en [1..100]");
        }
        this.baseCentavos = baseCentavos;
        this.porcentajeComision = porcentajeComision;
    }

    @Override
    public long calcularPagoMensualCentavos(int horasTrabajadas, long ventasMesCentavos) {
        validarParametrosMes(horasTrabajadas, ventasMesCentavos);
        return baseCentavos + (ventasMesCentavos * porcentajeComision) / 100;
    }
}
