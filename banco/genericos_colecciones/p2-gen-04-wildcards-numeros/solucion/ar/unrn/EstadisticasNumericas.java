package ar.unrn;

import java.util.List;
import java.util.Objects;

public class EstadisticasNumericas {
    public static double sumar(List<? extends Number> numeros) {
        Objects.requireNonNull(numeros);
        double total = 0.0;
        for (Number n : numeros) {
            total += n.doubleValue();
        }
        return total;
    }

    public static double promedio(List<? extends Number> numeros) {
        if (numeros == null || numeros.isEmpty()) {
            throw new IllegalArgumentException("La lista no puede estar vacía");
        }
        return sumar(numeros) / numeros.size();
    }

    public static <T> void copiar(List<? extends T> origen, List<? super T> destino) {
        Objects.requireNonNull(origen);
        Objects.requireNonNull(destino);
        destino.addAll(origen);
    }
}
