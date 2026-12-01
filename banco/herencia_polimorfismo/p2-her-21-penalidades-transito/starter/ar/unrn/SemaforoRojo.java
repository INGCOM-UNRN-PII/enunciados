package ar.unrn;

import java.time.LocalDate;

public class SemaforoRojo extends Infraccion {
    public SemaforoRojo(String patente, LocalDate fecha) {
        super(patente, fecha);
        throw new UnsupportedOperationException("Completar");
    }

    @Override
    public long calcularMultaCentavos() {
        throw new UnsupportedOperationException("Completar");
    }

    @Override
    public int puntosDescontados() {
        throw new UnsupportedOperationException("Completar");
    }
}
