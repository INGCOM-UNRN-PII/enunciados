package ar.unrn;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class ArbolMetricasBST<T extends Comparable<T>> {
    private static class Nodo<T> {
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
            throw new IllegalArgumentException("No se permiten valores nulos");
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

    public int altura() {
        return alturaRec(raiz);
    }

    private int alturaRec(Nodo<T> nodo) {
        if (nodo == null) {
            return -1;
        }
        return 1 + Math.max(alturaRec(nodo.izq), alturaRec(nodo.der));
    }

    public int contarHojas() {
        return contarHojasRec(raiz);
    }

    private int contarHojasRec(Nodo<T> nodo) {
        if (nodo == null) {
            return 0;
        }
        if (nodo.izq == null && nodo.der == null) {
            return 1;
        }
        return contarHojasRec(nodo.izq) + contarHojasRec(nodo.der);
    }

    public int contarNodos() {
        return contarNodosRec(raiz);
    }

    private int contarNodosRec(Nodo<T> nodo) {
        if (nodo == null) {
            return 0;
        }
        return 1 + contarNodosRec(nodo.izq) + contarNodosRec(nodo.der);
    }

    public int nivelDe(T valor) {
        if (valor == null) {
            return -1;
        }
        Nodo<T> actual = raiz;
        int nivel = 0;
        while (actual != null) {
            int cmp = valor.compareTo(actual.valor);
            if (cmp == 0) {
                return nivel;
            }
            actual = (cmp < 0) ? actual.izq : actual.der;
            nivel++;
        }
        return -1;
    }

    public List<T> recorridoPorNiveles() {
        List<T> resultado = new ArrayList<>();
        if (raiz == null) {
            return resultado;
        }
        Queue<Nodo<T>> cola = new ArrayDeque<>();
        cola.add(raiz);
        while (!cola.isEmpty()) {
            Nodo<T> actual = cola.poll();
            resultado.add(actual.valor);
            if (actual.izq != null) {
                cola.add(actual.izq);
            }
            if (actual.der != null) {
                cola.add(actual.der);
            }
        }
        return resultado;
    }
}
