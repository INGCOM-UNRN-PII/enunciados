package ar.unrn;

public class DescuentoPorCantidad implements ReglaDescuento {
    private final int minimoUnidades;
    private final double porcentaje;

    public DescuentoPorCantidad(int minimoUnidades, double porcentaje) {
        if (minimoUnidades <= 0 || porcentaje < 0 || porcentaje > 100) {
            throw new IllegalArgumentException("Parámetros inválidos");
        }
        this.minimoUnidades = minimoUnidades;
        this.porcentaje = porcentaje;
    }

    @Override
    public double calcularDescuento(Compra compra) {
        if (compra.cantidadUnidades() >= minimoUnidades) {
            return compra.montoBase() * (porcentaje / 100.0);
        }
        return 0.0;
    }
}
