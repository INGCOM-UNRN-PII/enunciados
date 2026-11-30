package ar.unrn;

public class DescuentoPorcentaje implements ReglaDescuento {
    private final double porcentaje;

    public DescuentoPorcentaje(double porcentaje) {
        if (porcentaje < 0 || porcentaje > 100) {
            throw new IllegalArgumentException("Porcentaje inválido");
        }
        this.porcentaje = porcentaje;
    }

    @Override
    public double calcularDescuento(Compra compra) {
        return compra.montoBase() * (porcentaje / 100.0);
    }
}
