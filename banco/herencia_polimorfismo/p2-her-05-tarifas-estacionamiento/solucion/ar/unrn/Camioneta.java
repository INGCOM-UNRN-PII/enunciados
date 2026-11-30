package ar.unrn;
public class Camioneta extends Vehiculo {
    private final boolean dobleCabina;
    public Camioneta(String patente, boolean dobleCabina) {
        super(patente);
        this.dobleCabina = dobleCabina;
    }
    @Override public double tarifaPorHora() { return dobleCabina ? 1800.0 : 1500.0; }
}
