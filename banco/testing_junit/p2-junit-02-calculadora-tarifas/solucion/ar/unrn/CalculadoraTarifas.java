package ar.unrn;

public class CalculadoraTarifas {
    private static final double COSTO_BASE = 1500.0;
    private static final double TARIFA_POR_KG = 200.0;
    private static final double TARIFA_POR_KM = 15.0;

    public DesgloseTarifa calcular(double pesoKg, int distanciaKm, ModalidadEnvio modalidad) {
        if (pesoKg <= 0 || pesoKg > 50.0) {
            throw new IllegalArgumentException("Peso fuera de rango (0, 50]: " + pesoKg);
        }
        if (distanciaKm <= 0) {
            throw new IllegalArgumentException("La distancia debe ser positiva");
        }
        if (modalidad == null) {
            throw new IllegalArgumentException("La modalidad no puede ser nula");
        }
        double costoPeso = pesoKg * TARIFA_POR_KG;
        double costoDistancia = distanciaKm * TARIFA_POR_KM;
        double subtotal = COSTO_BASE + costoPeso + costoDistancia;
        double recargo = (modalidad == ModalidadEnvio.EXPRESS) ? subtotal * 0.5 : 0.0;
        double total = subtotal + recargo;
        return new DesgloseTarifa(COSTO_BASE, costoPeso, costoDistancia, recargo, total);
    }
}
