package ar.unrn;

import java.time.LocalDate;

public class SemaforoRojo extends Infraccion {
    public SemaforoRojo(String patente, LocalDate fecha) {
        super(patente, fecha);
    }

    @Override
    public long calcularMultaCentavos() {
        return 45000L;
    }

    @Override
    public int puntosDescontados() {
        return 10;
    }
}
