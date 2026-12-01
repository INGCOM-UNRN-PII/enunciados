package ar.unrn;

public enum CategoriaVehiculo {
    MOTO(500.0),
    AUTO(1000.0),
    CAMION(2500.0);

    private final double tarifaBase;

    CategoriaVehiculo(double tarifaBase) {
        this.tarifaBase = tarifaBase;
    }

    public double tarifaBase() {
        return tarifaBase;
    }
}
