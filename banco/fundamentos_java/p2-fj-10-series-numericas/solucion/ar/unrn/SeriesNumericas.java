package ar.unrn;

public class SeriesNumericas {
    public static double sumaArmonica(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("n debe ser positivo");
        }
        double suma = 0.0;
        for (int k = 1; k <= n; k++) {
            suma += 1.0 / k;
        }
        return suma;
    }

    public static double aproximarPiLeibniz(int terminos) {
        if (terminos <= 0) {
            throw new IllegalArgumentException("terminos debe ser positivo");
        }
        double suma = 0.0;
        for (int k = 0; k < terminos; k++) {
            double term = 1.0 / (2 * k + 1);
            suma += (k % 2 == 0) ? term : -term;
        }
        return 4.0 * suma;
    }
}
