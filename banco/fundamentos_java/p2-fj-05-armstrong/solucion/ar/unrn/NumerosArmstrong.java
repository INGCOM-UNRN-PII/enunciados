package ar.unrn;

public class NumerosArmstrong {
    private static int potenciaEntera(int base, int exp) {
        int res = 1;
        for (int i = 0; i < exp; i++) {
            res *= base;
        }
        return res;
    }

    public static boolean esArmstrong(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n no puede ser negativo");
        }
        int digitos = (n == 0) ? 1 : (int) Math.log10(n) + 1;
        int tmp = n;
        int suma = 0;
        while (tmp > 0) {
            int d = tmp % 10;
            suma += potenciaEntera(d, digitos);
            tmp /= 10;
        }
        return suma == n;
    }

    public static int contarEnRango(int desde, int hasta) {
        if (desde < 0 || desde > hasta) {
            throw new IllegalArgumentException("Rango inválido");
        }
        int cont = 0;
        for (int i = desde; i <= hasta; i++) {
            if (esArmstrong(i)) {
                cont++;
            }
        }
        return cont;
    }
}
