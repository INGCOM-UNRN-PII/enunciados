package ar.unrn;
import java.util.List;
public class DescuentoCompuesto implements ReglaDescuento {
    private final List<ReglaDescuento> reglas;
    public DescuentoCompuesto(List<ReglaDescuento> reglas) {
        if (reglas == null) throw new IllegalArgumentException("Lista nula");
        this.reglas = List.copyOf(reglas);
    }
    @Override public double aplicar(double precio) {
        double actual = precio;
        for (ReglaDescuento r : reglas) {
            actual = r.aplicar(actual);
        }
        return actual;
    }
}
