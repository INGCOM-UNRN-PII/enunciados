package ar.unrn;

import java.util.ArrayList;
import java.util.List;

public class ArbolRangoBST<T extends Comparable<T>> {
    private static class Nodo<T> {
        T valor;
        Nodo<T> izq;
        Nodo<T> der;

        Nodo(T valor) {
            this.valor = valor;
        }
    }

    private Nodo<T> raiz;

    public void insertar(T valor) {
        if (valor == null) {
            throw new IllegalArgumentException("Valor nulo");
        }
        raiz = insertarRec(raiz, valor);
    }

    private Nodo<T> insertarRec(Nodo<T> nodo, T valor) {
        if (nodo == null) {
            return new Nodo<>(valor);
        }
        int cmp = valor.compareTo(nodo.valor);
        if (cmp < 0) {
            nodo.izq = insertarRec(nodo.izq, valor);
        } else if (cmp > 0) {
            nodo.der = insertarRec(nodo.der, valor);
        }
        return nodo;
    }

    public boolean eliminar(T valor) {
        if (valor == null || !contiene(valor)) {
            return false;
        }
        raiz = eliminarRec(raiz, valor);
        return true;
    }

    private Nodo<T> eliminarRec(Nodo<T> nodo, T valor) {
        if (nodo == null) {
            return null;
        }
        int cmp = valor.compareTo(nodo.valor);
        if (cmp < 0) {
            nodo.izq = eliminarRec(nodo.izq, valor);
        } else if (cmp > 0) {
            nodo.der = eliminarRec(nodo.der, valor);
        } else {
            if (nodo.izq == null) {
                return nodo.der;
            }
            if (nodo.der == null) {
                return nodo.izq;
            }
            Nodo<T> sucesor = minimoNodo(nodo.der);
            nodo.valor = sucesor.valor;
            nodo.der = eliminarRec(nodo.der, sucesor.valor);
        }
        return nodo;
    }

    private Nodo<T> minimoNodo(Nodo<T> nodo) {
        while (nodo.izq != null) {
            nodo = nodo.izq;
        }
        return nodo;
    }

    public boolean contiene(T valor) {
        if (valor == null) return false;
        Nodo<T> actual = raiz;
        while (actual != null) {
            int cmp = valor.compareTo(actual.valor);
            if (cmp == 0) return true;
            actual = (cmp < 0) ? actual.izq : actual.der;
        }
        return false;
    }

    public List<T> enRango(T desde, T hasta) {
        if (desde == null || hasta == null || desde.compareTo(hasta) > 0) {
            throw new IllegalArgumentException("Rango inválido");
        }
        List<T> res = new ArrayList<>();
        enRangoRec(raiz, desde, hasta, res);
        return res;
    }

    private void enRangoRec(Nodo<T> nodo, T desde, T hasta, List<T> res) {
        if (nodo == null) return;
        if (nodo.valor.compareTo(desde) > 0) {
            enRangoRec(nodo.izq, desde, hasta, res);
        }
        if (nodo.valor.compareTo(desde) >= 0 && nodo.valor.compareTo(hasta) <= 0) {
            res.add(nodo.valor);
        }
        if (nodo.valor.compareTo(hasta) < 0) {
            enRangoRec(nodo.der, desde, hasta, res);
        }
    }

    public List<T> inorden() {
        List<T> res = new ArrayList<>();
        inordenRec(raiz, res);
        return res;
    }

    private void inordenRec(Nodo<T> nodo, List<T> res) {
        if (nodo == null) return;
        inordenRec(nodo.izq, res);
        res.add(nodo.valor);
        inordenRec(nodo.der, res);
    }
}
