package ar.unrn;

import java.time.LocalDate;

public abstract class Infraccion {
    private final String patente;
    private final LocalDate fecha;

    protected Infraccion(String patente, LocalDate fecha) {
        if (patente == null || patente.isBlank() || fecha == null) {
            throw new IllegalArgumentException("Patente y fecha son obligatorias");
        }
        this.patente = patente.trim().toUpperCase();
        this.fecha = fecha;
    }

    public abstract long calcularMultaCentavos();

    public abstract int puntosDescontados();

    public String patente() {
        return patente;
    }

    public LocalDate fecha() {
        return fecha;
    }
}
