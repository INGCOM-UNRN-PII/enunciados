package ar.unrn;
public class Auto extends Vehiculo {
    public Auto(String patente) { super(patente); }
    @Override public double tarifaPorHora() { throw new UnsupportedOperationException("Completar"); }
}
