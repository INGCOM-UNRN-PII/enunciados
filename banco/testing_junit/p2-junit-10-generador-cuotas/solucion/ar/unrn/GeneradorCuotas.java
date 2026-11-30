package ar.unrn;

import java.util.ArrayList;
import java.util.List;

public class GeneradorCuotas {
    public static List<Long> generar(long totalCentavos, int cantidadCuotas) {
        if (totalCentavos <= 0 || cantidadCuotas < 1) {
            throw new IllegalArgumentException("Total y cuotas deben ser positivos");
        }
        long base = totalCentavos / cantidadCuotas;
        long resto = totalCentavos % cantidadCuotas;
        List<Long> cuotas = new ArrayList<>(cantidadCuotas);
        for (int i = 0; i < cantidadCuotas - 1; i++) {
            cuotas.add(base);
        }
        cuotas.add(base + resto);
        return cuotas;
    }
}
