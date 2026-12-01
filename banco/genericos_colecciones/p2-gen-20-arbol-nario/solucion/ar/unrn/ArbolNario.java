package ar.unrn;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Queue;
import java.util.function.Predicate;

public class ArbolNario<T> {
    private final NodoArbol<T> raiz;

    public ArbolNario(T valorRaiz) {
        this.raiz = new NodoArbol<>(valorRaiz);
    }

    public NodoArbol<T> raiz() {
        return raiz;
    }

    public List<T> preorden() {
        List<T> res = new ArrayList<>();
        preordenRec(raiz, res);
        return res;
    }

    private void preordenRec(NodoArbol<T> nodo, List<T> res) {
        res.add(nodo.valor());
        for (NodoArbol<T> h : nodo.hijos()) {
            preordenRec(h, res);
        }
    }

    public List<T> porNiveles() {
        List<T> res = new ArrayList<>();
        Queue<NodoArbol<T>> cola = new ArrayDeque<>();
        cola.add(raiz);
        while (!cola.isEmpty()) {
            NodoArbol<T> actual = cola.poll();
            res.add(actual.valor());
            cola.addAll(actual.hijos());
        }
        return res;
    }

    public int altura() {
        return alturaRec(raiz);
    }

    private int alturaRec(NodoArbol<T> nodo) {
        int maxHijo = 0;
        for (NodoArbol<T> h : nodo.hijos()) {
            maxHijo = Math.max(maxHijo, alturaRec(h));
        }
        return 1 + maxHijo;
    }

    public int cantidadNodos() {
        return preorden().size();
    }

    public Optional<NodoArbol<T>> buscar(Predicate<? super T> predicado) {
        if (predicado == null) {
            throw new IllegalArgumentException("El predicado no puede ser nulo");
        }
        Queue<NodoArbol<T>> cola = new ArrayDeque<>();
        cola.add(raiz);
        while (!cola.isEmpty()) {
            NodoArbol<T> actual = cola.poll();
            if (predicado.test(actual.valor())) {
                return Optional.of(actual);
            }
            cola.addAll(actual.hijos());
        }
        return Optional.empty();
    }
}
