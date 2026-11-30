package ar.unrn;
public class Moto extends Vehiculo {
    public Moto(String patente) { super(patente); }
    @Override public double tarifaPorHora() { return 500.0; }
}
