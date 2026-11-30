package ar.unrn;

public class VehiculoElectrico implements Transporte {
    private final String patente;
    private double kwhDisponibles;
    private final double consumoKwhPorKm;
    private final double precioKwh;

    public VehiculoElectrico(String patente, double kwhDisponibles, double consumoKwhPorKm, double precioKwh) {
        if (patente == null || patente.isBlank() || kwhDisponibles < 0 || consumoKwhPorKm <= 0 || precioKwh < 0) {
            throw new IllegalArgumentException("Datos inválidos");
        }
        this.patente = patente;
        this.kwhDisponibles = kwhDisponibles;
        this.consumoKwhPorKm = consumoKwhPorKm;
        this.precioKwh = precioKwh;
    }

    @Override public String patente() { return patente; }
    @Override public double autonomiaKm() { return kwhDisponibles / consumoKwhPorKm; }

    @Override
    public double costoViaje(double km) {
        if (km < 0) throw new IllegalArgumentException("Km negativos");
        if (km > autonomiaKm()) throw new IllegalStateException("Autonomía insuficiente");
        return km * consumoKwhPorKm * precioKwh;
    }

    public void recargarBateria(double kwh) {
        if (kwh <= 0) throw new IllegalArgumentException("KWh positivos requeridos");
        kwhDisponibles += kwh;
    }
}
