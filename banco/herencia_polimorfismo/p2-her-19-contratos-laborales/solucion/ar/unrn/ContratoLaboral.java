package ar.unrn;

public abstract class ContratoLaboral {
    private final String empleado;
    private final String legajo;

    protected ContratoLaboral(String empleado, String legajo) {
        if (empleado == null || empleado.isBlank() || legajo == null || legajo.isBlank()) {
            throw new IllegalArgumentException("Empleado y legajo son obligatorios");
        }
        this.empleado = empleado.trim();
        this.legajo = legajo.trim();
    }

    protected void validarParametrosMes(int horasTrabajadas, long ventasMesCentavos) {
        if (horasTrabajadas < 0 || ventasMesCentavos < 0) {
            throw new IllegalArgumentException("Horas y ventas deben ser >= 0");
        }
    }

    public abstract long calcularPagoMensualCentavos(int horasTrabajadas, long ventasMesCentavos);

    public String empleado() {
        return empleado;
    }

    public String legajo() {
        return legajo;
    }
}
