package ar.unrn;

public class TarifaEstadiaLarga implements CalculadorTarifa {
    private final int minNoches;
    private final double descuento;

    public TarifaEstadiaLarga(int minNoches, double descuento) {
        if (minNoches < 1 || descuento < 0 || descuento > 1.0) {
            throw new IllegalArgumentException("Parámetros de tarifa inválidos");
        }
        this.minNoches = minNoches;
        this.descuento = descuento;
    }

    @Override
    public double calcularTotal(int noches, double precioBaseNoche) {
        double bruto = noches * precioBaseNoche;
        return noches >= minNoches ? bruto * (1.0 - descuento) : bruto;
    }
}
