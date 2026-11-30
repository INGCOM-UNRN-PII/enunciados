package ar.unrn;
public class VehiculoElectrico implements Transporte {
    public VehiculoElectrico(String patente, double kwhDisponibles, double consumoKwhPorKm, double precioKwh) {
        throw new UnsupportedOperationException("Completar");
    }
    @Override public String patente() { throw new UnsupportedOperationException("Completar"); }
    @Override public double autonomiaKm() { throw new UnsupportedOperationException("Completar"); }
    @Override public double costoViaje(double km) { throw new UnsupportedOperationException("Completar"); }
    public void recargarBateria(double kwh) { throw new UnsupportedOperationException("Completar"); }
}
