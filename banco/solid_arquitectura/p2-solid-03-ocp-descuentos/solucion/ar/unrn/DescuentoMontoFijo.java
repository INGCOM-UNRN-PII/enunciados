package ar.unrn;

public class DescuentoMontoFijo implements ReglaDescuento {
    private final double monto;

    public DescuentoMontoFijo(double monto) {
        if (monto < 0) {
            throw new IllegalArgumentException("Monto negativo");
        }
        this.monto = monto;
    }

    @Override
    public double calcularDescuento(Compra compra) {
        return Math.min(monto, compra.montoBase());
    }
}
