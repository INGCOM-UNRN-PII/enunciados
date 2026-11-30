package ar.unrn;

public class Collatz {
    public static int pasosHastaUno(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("n debe ser positivo");
        }
        long actual = n;
        int pasos = 0;
        while (actual != 1) {
            actual = (actual % 2 == 0) ? actual / 2 : 3 * actual + 1;
            pasos++;
        }
        return pasos;
    }

    public static long maximoEnSecuencia(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("n debe ser positivo");
        }
        long actual = n;
        long max = n;
        while (actual != 1) {
            actual = (actual % 2 == 0) ? actual / 2 : 3 * actual + 1;
            if (actual > max) {
                max = actual;
            }
        }
        return max;
    }
}
