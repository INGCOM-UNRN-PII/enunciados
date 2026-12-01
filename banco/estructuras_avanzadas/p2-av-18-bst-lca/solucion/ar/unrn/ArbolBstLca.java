package ar.unrn;

import java.util.NoSuchElementException;

public class ArbolBstLca<T extends Comparable<T>> {

    private static final class Nodo<T> {
        final T valor;
        Nodo<T> izq;
        Nodo<T> der;

        Nodo(T valor) {
            this.valor = valor;
        }
    }

    private Nodo<T> raiz;

    public void insertar(T valor) {
        if (valor == null) {
            throw new IllegalArgumentException("El valor no puede ser nulo");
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

    public boolean contiene(T valor) {
        if (valor == null) {
            return false;
        }
        Nodo<T> actual = raiz;
        while (actual != null) {
            int cmp = valor.compareTo(actual.valor);
            if (cmp == 0) return true;
            actual = cmp < 0 ? actual.izq : actual.der;
        }
        return false;
    }

    public T lca(T a, T b) {
        validarPresentes(a, b);
        return buscarLca(raiz, a, b).valor;
    }

    public int distancia(T a, T b) {
        validarPresentes(a, b);
        Nodo<T> ancestro = buscarLca(raiz, a, b);
        return profundidadDesde(ancestro, a) + profundidadDesde(ancestro, b);
    }

    private void validarPresentes(T a, T b) {
        if (a == null || b == null) {
            throw new IllegalArgumentException("Las claves no pueden ser nulas");
        }
        if (!contiene(a) || !contiene(b)) {
            throw new NoSuchElementException("Ambos valores deben existir en el árbol");
        }
    }

    private Nodo<T> buscarLca(Nodo<T> nodo, T a, T b) {
        Nodo<T> actual = nodo;
        while (actual != null) {
            if (a.compareTo(actual.valor) < 0 && b.compareTo(actual.valor) < 0) {
                actual = actual.izq;
            } else if (a.compareTo(actual.valor) > 0 && b.compareTo(actual.valor) > 0) {
                actual = actual.der;
            } else {
                return actual;
            }
        }
        throw new NoSuchElementException("LCA no encontrado");
    }

    private int profundidadDesde(Nodo<T> desde, T objetivo) {
        int dist = 0;
        Nodo<T> actual = desde;
        while (actual != null) {
            int cmp = objetivo.compareTo(actual.valor);
            if (cmp == 0) return dist;
            actual = cmp < 0 ? actual.izq : actual.der;
            dist++;
        }
        throw new NoSuchElementException("Objetivo no encontrado");
    }
}
