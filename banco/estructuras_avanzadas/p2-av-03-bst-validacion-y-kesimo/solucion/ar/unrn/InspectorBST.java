package ar.unrn;

import java.util.ArrayList;
import java.util.List;

public class InspectorBST {
    public boolean esBSTValido(NodoArbol raiz) {
        return esValidoRango(raiz, null, null);
    }

    private boolean esValidoRango(NodoArbol nodo, Integer min, Integer max) {
        if (nodo == null) {
            return true;
        }
        if (min != null && nodo.valor <= min) {
            return false;
        }
        if (max != null && nodo.valor >= max) {
            return false;
        }
        return esValidoRango(nodo.izquierdo, min, nodo.valor)
                && esValidoRango(nodo.derecho, nodo.valor, max);
    }

    public int kEsimoMenor(NodoArbol raiz, int k) {
        if (raiz == null || k <= 0 || !esBSTValido(raiz)) {
            throw new IllegalArgumentException("Árbol inválido o k fuera de rango");
        }
        List<Integer> inorden = new ArrayList<>();
        recolectar(raiz, inorden, k);
        if (k > inorden.size()) {
            throw new IllegalArgumentException("k supera la cantidad de nodos");
        }
        return inorden.get(k - 1);
    }

    private void recolectar(NodoArbol nodo, List<Integer> lista, int k) {
        if (nodo == null || lista.size() >= k) {
            return;
        }
        recolectar(nodo.izquierdo, lista, k);
        if (lista.size() < k) {
            lista.add(nodo.valor);
            recolectar(nodo.derecho, lista, k);
        }
    }
}
