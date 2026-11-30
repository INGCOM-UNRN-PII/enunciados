package ar.unrn;

public class VehiculoCombustion implements Transporte {
    private final String patente;
    private double litrosEnTanque;
    private final double consumoLitrosPorKm;
    private final double precioLitro;

    public VehiculoCombustion(String patente, double litrosEnTanque, double consumoLitrosPorKm, double precioLitro) {
        if (patente == null || patente.isBlank() || litrosEnTanque < 0 || consumoLitrosPorKm <= 0 || precioLitro < 0) {
            throw new IllegalArgumentException("Datos inválidos");
        }
        this.patente = patente;
        this.litrosEnTanque = litrosEnTanque;
        this.consumoLitrosPorKm = consumoLitrosPorKm;
        this.precioLitro = precioLitro;
    }

    @Override public String patente() { return patente; }
    @Override public double autonomiaKm() { return litrosEnTanque / consumoLitrosPorKm; }

    @Override
    public double costoViaje(double km) {
        if (km < 0) throw new IllegalArgumentException("Km negativos");
        if (km > autonomiaKm()) throw new IllegalStateException("Autonomía insuficiente");
        return km * consumoLitrosPorKm * precioLitro;
    }

    public void cargarCombustible(double litros) {
        if (litros <= 0) throw new IllegalArgumentException("Litros positivos requeridos");
        litrosEnTanque += litros;
    }
}
