package ar.unrn;

public abstract class ContratoLaboral {
    protected ContratoLaboral(String empleado, String legajo) {
        throw new UnsupportedOperationException("Completar");
    }

    public abstract long calcularPagoMensualCentavos(int horasTrabajadas, long ventasMesCentavos);

    public String empleado() {
        throw new UnsupportedOperationException("Completar");
    }

    public String legajo() {
        throw new UnsupportedOperationException("Completar");
    }
}
