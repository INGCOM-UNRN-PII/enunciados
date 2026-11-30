package ar.unrn;

import java.util.ArrayList;
import java.util.List;

public class ArbolBST<T extends Comparable<T>> {
    private static class Nodo<T> {
        final T valor;
        Nodo<T> izq;
        Nodo<T> der;

        Nodo(T valor) {
            this.valor = valor;
        }
    }

    private Nodo<T> raiz;
    private int cantidad;

    public boolean insertar(T valor) {
        if (valor == null) {
            throw new IllegalArgumentException("No se permiten valores nulos");
        }
        if (raiz == null) {
            raiz = new Nodo<>(valor);
            cantidad++;
            return true;
        }
        Nodo<T> actual = raiz;
        while (true) {
            int cmp = valor.compareTo(actual.valor);
            if (cmp == 0) {
                return false;
            } else if (cmp < 0) {
                if (actual.izq == null) {
                    actual.izq = new Nodo<>(valor);
                    cantidad++;
                    return true;
                }
                actual = actual.izq;
            } else {
                if (actual.der == null) {
                    actual.der = new Nodo<>(valor);
                    cantidad++;
                    return true;
                }
                actual = actual.der;
            }
        }
    }

    public boolean contiene(T valor) {
        if (valor == null) {
            return false;
        }
        Nodo<T> actual = raiz;
        while (actual != null) {
            int cmp = valor.compareTo(actual.valor);
            if (cmp == 0) {
                return true;
            }
            actual = (cmp < 0) ? actual.izq : actual.der;
        }
        return false;
    }

    public T minimo() {
        if (estaVacio()) {
            throw new IllegalStateException("El árbol está vacío");
        }
        Nodo<T> actual = raiz;
        while (actual.izq != null) {
            actual = actual.izq;
        }
        return actual.valor;
    }

    public T maximo() {
        if (estaVacio()) {
            throw new IllegalStateException("El árbol está vacío");
        }
        Nodo<T> actual = raiz;
        while (actual.der != null) {
            actual = actual.der;
        }
        return actual.valor;
    }

    public List<T> inorden() {
        List<T> res = new ArrayList<>(cantidad);
        inordenRec(raiz, res);
        return res;
    }

    public List<T> preorden() {
        List<T> res = new ArrayList<>(cantidad);
        preordenRec(raiz, res);
        return res;
    }

    public List<T> postorden() {
        List<T> res = new ArrayList<>(cantidad);
        postordenRec(raiz, res);
        return res;
    }

    public int tamanio() {
        return cantidad;
    }

    public boolean estaVacio() {
        return cantidad == 0;
    }

    private void inordenRec(Nodo<T> nodo, List<T> res) {
        if (nodo == null) return;
        inordenRec(nodo.izq, res);
        res.add(nodo.valor);
        inordenRec(nodo.der, res);
    }

    private void preordenRec(Nodo<T> nodo, List<T> res) {
        if (nodo == null) return;
        res.add(nodo.valor);
        preordenRec(nodo.izq, res);
        preordenRec(nodo.der, res);
    }

    private void postordenRec(Nodo<T> nodo, List<T> res) {
        if (nodo == null) return;
        postordenRec(nodo.izq, res);
        postordenRec(nodo.der, res);
        res.add(nodo.valor);
    }
}
