package ar.unrn;

public abstract class Vehiculo {
    private final String patente;
    protected Vehiculo(String patente) {
        if (patente == null || patente.isBlank()) throw new IllegalArgumentException("Patente obligatoria");
        this.patente = patente;
    }
    public String patente() { return patente; }
    public abstract double tarifaPorHora();
}
