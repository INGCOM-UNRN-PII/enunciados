package ar.unrn;

public class SegmentTreeMin {
    private final int n;
    private final int[] tree;

    public SegmentTreeMin(int[] datos) {
        if (datos == null || datos.length == 0) {
            throw new IllegalArgumentException("El arreglo no puede ser nulo ni vacío");
        }
        this.n = datos.length;
        this.tree = new int[4 * n];
        construir(datos, 1, 0, n - 1);
    }

    private void construir(int[] datos, int nodo, int ini, int fin) {
        if (ini == fin) {
            tree[nodo] = datos[ini];
            return;
        }
        int mid = (ini + fin) >>> 1;
        construir(datos, 2 * nodo, ini, mid);
        construir(datos, 2 * nodo + 1, mid + 1, fin);
        tree[nodo] = Math.min(tree[2 * nodo], tree[2 * nodo + 1]);
    }

    public void actualizar(int indice, int nuevoValor) {
        if (indice < 0 || indice >= n) {
            throw new IllegalArgumentException("Índice fuera de rango");
        }
        actualizarRec(1, 0, n - 1, indice, nuevoValor);
    }

    private void actualizarRec(int nodo, int ini, int fin, int idx, int val) {
        if (ini == fin) {
            tree[nodo] = val;
            return;
        }
        int mid = (ini + fin) >>> 1;
        if (idx <= mid) {
            actualizarRec(2 * nodo, ini, mid, idx, val);
        } else {
            actualizarRec(2 * nodo + 1, mid + 1, fin, idx, val);
        }
        tree[nodo] = Math.min(tree[2 * nodo], tree[2 * nodo + 1]);
    }

    public int minimoEnRango(int desde, int hasta) {
        if (desde < 0 || hasta >= n || desde > hasta) {
            throw new IllegalArgumentException("Rango inválido");
        }
        return consultarRec(1, 0, n - 1, desde, hasta);
    }

    private int consultarRec(int nodo, int ini, int fin, int l, int r) {
        if (l <= ini && fin <= r) {
            return tree[nodo];
        }
        int mid = (ini + fin) >>> 1;
        int res = Integer.MAX_VALUE;
        if (l <= mid) {
            res = Math.min(res, consultarRec(2 * nodo, ini, mid, l, r));
        }
        if (r > mid) {
            res = Math.min(res, consultarRec(2 * nodo + 1, mid + 1, fin, l, r));
        }
        return res;
    }
}
