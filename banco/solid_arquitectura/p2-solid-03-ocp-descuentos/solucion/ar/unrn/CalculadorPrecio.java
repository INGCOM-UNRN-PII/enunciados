package ar.unrn;

import java.util.List;

public class CalculadorPrecio {
    public double precioFinal(Compra compra, List<ReglaDescuento> reglas) {
        if (compra == null || reglas == null) {
            throw new IllegalArgumentException("Compra y reglas son obligatorias");
        }
        double totalDescuento = 0.0;
        for (ReglaDescuento regla : reglas) {
            totalDescuento += Math.max(0.0, regla.calcularDescuento(compra));
        }
        return Math.max(0.0, compra.montoBase() - totalDescuento);
    }
}
