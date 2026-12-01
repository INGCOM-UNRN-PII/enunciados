package ar.unrn;

public class ContratoRelacionDependencia extends ContratoLaboral {
    private final long sueldoBasicoCentavos;
    private final long bonoPresentismoCentavos;

    public ContratoRelacionDependencia(String empleado, String legajo,
                                       long sueldoBasicoCentavos, long bonoPresentismoCentavos) {
        super(empleado, legajo);
        if (sueldoBasicoCentavos <= 0 || bonoPresentismoCentavos < 0) {
            throw new IllegalArgumentException("Sueldo básico debe ser > 0 y bono >= 0");
        }
        this.sueldoBasicoCentavos = sueldoBasicoCentavos;
        this.bonoPresentismoCentavos = bonoPresentismoCentavos;
    }

    @Override
    public long calcularPagoMensualCentavos(int horasTrabajadas, long ventasMesCentavos) {
        validarParametrosMes(horasTrabajadas, ventasMesCentavos);
        return horasTrabajadas >= 160
                ? sueldoBasicoCentavos + bonoPresentismoCentavos
                : sueldoBasicoCentavos;
    }
}
