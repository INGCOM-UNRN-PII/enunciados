package ar.unrn;

import java.util.HashSet;
import java.util.Set;

public class NumerosFelices {
    private static int sumaCuadradosDigitos(int n) {
        int suma = 0;
        while (n > 0) {
            int d = n % 10;
            suma += d * d;
            n /= 10;
        }
        return suma;
    }

    public static boolean esFeliz(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("n debe ser positivo");
        }
        Set<Integer> vistos = new HashSet<>();
        int actual = n;
        while (actual != 1 && vistos.add(actual)) {
            actual = sumaCuadradosDigitos(actual);
        }
        return actual == 1;
    }

    public static int siguienteFeliz(int desde) {
        if (desde <= 0) {
            throw new IllegalArgumentException("desde debe ser positivo");
        }
        int candidato = desde;
        while (!esFeliz(candidato)) {
            candidato++;
        }
        return candidato;
    }
}
