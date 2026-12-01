package ar.unrn;

public class ContratoPorHora extends ContratoLaboral {
    private final long tarifaHoraCentavos;

    public ContratoPorHora(String empleado, String legajo, long tarifaHoraCentavos) {
        super(empleado, legajo);
        if (tarifaHoraCentavos <= 0) {
            throw new IllegalArgumentException("La tarifa por hora debe ser positiva");
        }
        this.tarifaHoraCentavos = tarifaHoraCentavos;
    }

    @Override
    public long calcularPagoMensualCentavos(int horasTrabajadas, long ventasMesCentavos) {
        validarParametrosMes(horasTrabajadas, ventasMesCentavos);
        int normales = Math.min(horasTrabajadas, 160);
        int extras = Math.max(0, horasTrabajadas - 160);
        return normales * tarifaHoraCentavos + extras * ((tarifaHoraCentavos * 3) / 2);
    }
}
