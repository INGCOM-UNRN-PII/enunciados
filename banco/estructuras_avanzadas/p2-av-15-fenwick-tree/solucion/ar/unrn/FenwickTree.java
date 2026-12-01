package ar.unrn;

public class FenwickTree {
    private final int n;
    private final long[] tree;

    public FenwickTree(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("n debe ser positivo");
        }
        this.n = n;
        this.tree = new long[n + 1];
    }

    public FenwickTree(int[] valoresIniciales) {
        if (valoresIniciales == null || valoresIniciales.length == 0) {
            throw new IllegalArgumentException("El arreglo inicial no puede ser nulo ni vacío");
        }
        this.n = valoresIniciales.length;
        this.tree = new long[n + 1];
        for (int i = 0; i < n; i++) {
            sumarEn(i, valoresIniciales[i]);
        }
    }

    public void sumarEn(int indice, long delta) {
        validarIndice(indice);
        for (int i = indice + 1; i <= n; i += i & -i) {
            tree[i] += delta;
        }
    }

    public long sumaPrefijo(int hasta) {
        validarIndice(hasta);
        long suma = 0;
        for (int i = hasta + 1; i > 0; i -= i & -i) {
            suma += tree[i];
        }
        return suma;
    }

    public long sumaRango(int desde, int hasta) {
        if (desde < 0 || hasta >= n || desde > hasta) {
            throw new IllegalArgumentException("Rango inválido");
        }
        return desde == 0 ? sumaPrefijo(hasta) : sumaPrefijo(hasta) - sumaPrefijo(desde - 1);
    }

    private void validarIndice(int indice) {
        if (indice < 0 || indice >= n) {
            throw new IllegalArgumentException("Índice fuera de rango: " + indice);
        }
    }
}
