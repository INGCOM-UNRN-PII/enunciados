package ar.unrn;

import java.time.LocalDate;
import java.util.Objects;

public class BilleteraVirtual {
    private final long limiteDiarioCentavos;
    private final RelojFecha reloj;
    private long saldoCentavos = 0;
    private LocalDate fechaUltimoGasto;
    private long gastadoEnElDia = 0;

    public BilleteraVirtual(long limiteDiarioCentavos, RelojFecha reloj) {
        if (limiteDiarioCentavos <= 0) {
            throw new IllegalArgumentException("Límite diario debe ser positivo");
        }
        this.limiteDiarioCentavos = limiteDiarioCentavos;
        this.reloj = Objects.requireNonNull(reloj);
        this.fechaUltimoGasto = reloj.hoy();
    }

    public void acreditar(long centavos) {
        if (centavos <= 0) throw new IllegalArgumentException("Monto positivo");
        saldoCentavos += centavos;
    }

    public void pagar(long centavos) {
        if (centavos <= 0) throw new IllegalArgumentException("Monto positivo");
        actualizarDia();
        if (centavos > saldoCentavos) {
            throw new IllegalStateException("Saldo insuficiente");
        }
        if (gastadoEnElDia + centavos > limiteDiarioCentavos) {
            throw new IllegalStateException("Límite diario superado");
        }
        saldoCentavos -= centavos;
        gastadoEnElDia += centavos;
    }

    private void actualizarDia() {
        LocalDate hoy = reloj.hoy();
        if (!hoy.equals(fechaUltimoGasto)) {
            fechaUltimoGasto = hoy;
            gastadoEnElDia = 0;
        }
    }

    public long saldoCentavos() {
        return saldoCentavos;
    }

    public long cupoDisponibleHoy() {
        actualizarDia();
        return limiteDiarioCentavos - gastadoEnElDia;
    }
}
