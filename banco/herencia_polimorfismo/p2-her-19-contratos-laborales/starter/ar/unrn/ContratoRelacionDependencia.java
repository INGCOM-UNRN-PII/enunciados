package ar.unrn;

public class ContratoRelacionDependencia extends ContratoLaboral {
    public ContratoRelacionDependencia(String empleado, String legajo,
                                       long sueldoBasicoCentavos, long bonoPresentismoCentavos) {
        super(empleado, legajo);
        throw new UnsupportedOperationException("Completar");
    }

    @Override
    public long calcularPagoMensualCentavos(int horasTrabajadas, long ventasMesCentavos) {
        throw new UnsupportedOperationException("Completar");
    }
}
