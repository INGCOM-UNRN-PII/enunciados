package ar.unrn;
public class DescuentoMontoFijo implements ReglaDescuento {
    private final double monto;
    public DescuentoMontoFijo(double monto) {
        if (monto < 0) throw new IllegalArgumentException("Monto no negativo");
        this.monto = monto;
    }
    @Override public double aplicar(double precio) {
        if (precio < 0) throw new IllegalArgumentException("Precio no negativo");
        return Math.max(0.0, precio - monto);
    }
}
