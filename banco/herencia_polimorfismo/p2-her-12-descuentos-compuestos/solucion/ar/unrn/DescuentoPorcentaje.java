package ar.unrn;
public class DescuentoPorcentaje implements ReglaDescuento {
    private final double porcentaje;
    public DescuentoPorcentaje(double porcentaje) {
        if (porcentaje < 0 || porcentaje > 100) throw new IllegalArgumentException("Porcentaje [0,100]");
        this.porcentaje = porcentaje;
    }
    @Override public double aplicar(double precio) {
        if (precio < 0) throw new IllegalArgumentException("Precio no negativo");
        return precio * (1.0 - porcentaje / 100.0);
    }
}
