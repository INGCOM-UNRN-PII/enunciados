package ar.unrn;

public class ContratoPorHora extends ContratoLaboral {
    public ContratoPorHora(String empleado, String legajo, long tarifaHoraCentavos) {
        super(empleado, legajo);
        throw new UnsupportedOperationException("Completar");
    }

    @Override
    public long calcularPagoMensualCentavos(int horasTrabajadas, long ventasMesCentavos) {
        throw new UnsupportedOperationException("Completar");
    }
}
