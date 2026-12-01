package ar.unrn;

import java.time.LocalDate;

public abstract class Infraccion {
    protected Infraccion(String patente, LocalDate fecha) {
        throw new UnsupportedOperationException("Completar");
    }

    public abstract long calcularMultaCentavos();

    public abstract int puntosDescontados();

    public String patente() {
        throw new UnsupportedOperationException("Completar");
    }

    public LocalDate fecha() {
        throw new UnsupportedOperationException("Completar");
    }
}
