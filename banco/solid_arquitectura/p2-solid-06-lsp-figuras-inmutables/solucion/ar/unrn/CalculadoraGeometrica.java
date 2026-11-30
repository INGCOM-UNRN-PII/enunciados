package ar.unrn;

import java.util.List;

public class CalculadoraGeometrica {
    public double areaTotal(List<Figura> figuras) {
        if (figuras == null) throw new IllegalArgumentException("Lista nula");
        return figuras.stream().mapToDouble(Figura::area).sum();
    }

    public double perimetroTotal(List<Figura> figuras) {
        if (figuras == null) throw new IllegalArgumentException("Lista nula");
        return figuras.stream().mapToDouble(Figura::perimetro).sum();
    }
}
