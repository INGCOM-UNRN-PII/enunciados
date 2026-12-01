package ar.unrn;

import java.util.List;

public class CalculadoraFiscal {
    public static long totalImpuestos(List<ProductoFiscal> productos) {
        if (productos == null) {
            throw new IllegalArgumentException("La lista no puede ser nula");
        }
        long total = 0;
        for (ProductoFiscal p : productos) {
            if (p == null) {
                throw new IllegalArgumentException("Ningún producto puede ser nulo");
            }
            total += p.impuestoCentavos();
        }
        return total;
    }
}
