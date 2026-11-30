package ar.unrn;

import java.util.Comparator;
import java.util.List;

public class CalculadoraGeometrica {
    public double areaTotal(List<Figura> figuras) {
        if (figuras == null) throw new IllegalArgumentException("Lista nula");
        return figuras.stream().mapToDouble(Figura::area).sum();
    }

    public Figura mayorArea(List<Figura> figuras) {
        if (figuras == null || figuras.isEmpty()) {
            throw new IllegalArgumentException("La lista no puede estar vacía");
        }
        return figuras.stream().max(Comparator.comparingDouble(Figura::area)).orElseThrow();
    }
}
