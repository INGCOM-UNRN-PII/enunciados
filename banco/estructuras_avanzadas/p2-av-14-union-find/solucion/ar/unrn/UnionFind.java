package ar.unrn;

public class UnionFind {
    private final int[] padre;
    private final int[] rango;
    private int componentes;

    public UnionFind(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("n debe ser positivo");
        }
        this.padre = new int[n];
        this.rango = new int[n];
        this.componentes = n;
        for (int i = 0; i < n; i++) {
            padre[i] = i;
        }
    }

    public int encontrar(int x) {
        validarIndice(x);
        if (padre[x] != x) {
            padre[x] = encontrar(padre[x]);
        }
        return padre[x];
    }

    public boolean unir(int a, int b) {
        int ra = encontrar(a);
        int rb = encontrar(b);
        if (ra == rb) {
            return false;
        }
        if (rango[ra] < rango[rb]) {
            padre[ra] = rb;
        } else if (rango[ra] > rango[rb]) {
            padre[rb] = ra;
        } else {
            padre[rb] = ra;
            rango[ra]++;
        }
        componentes--;
        return true;
    }

    public boolean conectados(int a, int b) {
        return encontrar(a) == encontrar(b);
    }

    public int cantidadComponentes() {
        return componentes;
    }

    private void validarIndice(int x) {
        if (x < 0 || x >= padre.length) {
            throw new IllegalArgumentException("Índice fuera de rango: " + x);
        }
    }
}
