package ar.unrn;

import java.util.Arrays;

public class Kaprekar {
    public static int pasosKaprekar(int n) {
        if (n < 1 || n > 9998 || n % 1111 == 0) {
            throw new IllegalArgumentException("Número inválido para rutina de Kaprekar: " + n);
        }
        int actual = n;
        int pasos = 0;
        while (actual != 6174) {
            int[] digitos = new int[4];
            int tmp = actual;
            for (int i = 3; i >= 0; i--) {
                digitos[i] = tmp % 10;
                tmp /= 10;
            }
            Arrays.sort(digitos);
            int asc = digitos[0] * 1000 + digitos[1] * 100 + digitos[2] * 10 + digitos[3];
            int desc = digitos[3] * 1000 + digitos[2] * 100 + digitos[1] * 10 + digitos[0];
            actual = desc - asc;
            pasos++;
        }
        return pasos;
    }

    public static boolean esNumeroKaprekar(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("n debe ser positivo");
        }
        if (n == 1) {
            return true;
        }
        long sq = (long) n * n;
        long pow10 = 10;
        while (pow10 <= sq) {
            long der = sq % pow10;
            long izq = sq / pow10;
            if (der > 0 && izq + der == n) {
                return true;
            }
            pow10 *= 10;
        }
        return false;
    }
}
