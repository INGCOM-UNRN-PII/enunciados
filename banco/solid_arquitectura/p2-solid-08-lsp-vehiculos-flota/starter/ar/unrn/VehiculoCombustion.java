package ar.unrn;
public class VehiculoCombustion implements Transporte {
    public VehiculoCombustion(String patente, double litrosEnTanque, double consumoLitrosPorKm, double precioLitro) {
        throw new UnsupportedOperationException("Completar");
    }
    @Override public String patente() { throw new UnsupportedOperationException("Completar"); }
    @Override public double autonomiaKm() { throw new UnsupportedOperationException("Completar"); }
    @Override public double costoViaje(double km) { throw new UnsupportedOperationException("Completar"); }
    public void cargarCombustible(double litros) { throw new UnsupportedOperationException("Completar"); }
}
