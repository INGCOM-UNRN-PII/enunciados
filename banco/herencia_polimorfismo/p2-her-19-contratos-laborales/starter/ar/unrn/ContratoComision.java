package ar.unrn;

public class ContratoComision extends ContratoLaboral {
    public ContratoComision(String empleado, String legajo, long baseCentavos, int porcentajeComision) {
        super(empleado, legajo);
        throw new UnsupportedOperationException("Completar");
    }

    @Override
    public long calcularPagoMensualCentavos(int horasTrabajadas, long ventasMesCentavos) {
        throw new UnsupportedOperationException("Completar");
    }
}
