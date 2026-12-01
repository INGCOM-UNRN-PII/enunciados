package ar.unrn;

import java.util.Arrays;

public class CribaEratostenes {
    private static boolean[] generarCriba(int n) {
        boolean[] esPrimo = new boolean[n + 1];
        Arrays.fill(esPrimo, true);
        esPrimo[0] = false;
        esPrimo[1] = false;
        for (int p = 2; p * p <= n; p++) {
            if (esPrimo[p]) {
                for (int mult = p * p; mult <= n; mult += p) {
                    esPrimo[mult] = false;
                }
            }
        }
        return esPrimo;
    }

    public static int[] primosHasta(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n no puede ser negativo");
        }
        if (n < 2) {
            return new int[0];
        }
        boolean[] esPrimo = generarCriba(n);
        int cant = 0;
        for (int i = 2; i <= n; i++) {
            if (esPrimo[i]) cant++;
        }
        int[] primos = new int[cant];
        int idx = 0;
        for (int i = 2; i <= n; i++) {
            if (esPrimo[i]) {
                primos[idx++] = i;
            }
        }
        return primos;
    }

    public static int cantidadPrimosHasta(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n no puede ser negativo");
        }
        if (n < 2) {
            return 0;
        }
        boolean[] esPrimo = generarCriba(n);
        int cant = 0;
        for (int i = 2; i <= n; i++) {
            if (esPrimo[i]) cant++;
        }
        return cant;
    }
}
