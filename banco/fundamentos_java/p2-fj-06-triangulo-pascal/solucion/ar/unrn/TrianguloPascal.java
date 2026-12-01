package ar.unrn;

public class TrianguloPascal {
    public static long coeficienteBinomial(int n, int k) {
        if (n < 0 || k < 0 || k > n) {
            throw new IllegalArgumentException("Valores inválidos para coeficiente binomial");
        }
        if (k > n - k) {
            k = n - k;
        }
        long res = 1;
        for (int i = 0; i < k; i++) {
            res = res * (n - i) / (i + 1);
        }
        return res;
    }

    public static long[] fila(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n no puede ser negativo");
        }
        long[] res = new long[n + 1];
        res[0] = 1;
        for (int i = 1; i <= n; i++) {
            res[i] = res[i - 1] * (n - i + 1) / i;
        }
        return res;
    }
}
