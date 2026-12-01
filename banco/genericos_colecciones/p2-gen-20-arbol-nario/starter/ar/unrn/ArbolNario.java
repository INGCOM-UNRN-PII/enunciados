package ar.unrn;

import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

public class ArbolNario<T> {
    public ArbolNario(T valorRaiz) {
        throw new UnsupportedOperationException("Completar");
    }

    public NodoArbol<T> raiz() {
        throw new UnsupportedOperationException("Completar");
    }

    public List<T> preorden() {
        throw new UnsupportedOperationException("Completar");
    }

    public List<T> porNiveles() {
        throw new UnsupportedOperationException("Completar");
    }

    public int altura() {
        throw new UnsupportedOperationException("Completar");
    }

    public int cantidadNodos() {
        throw new UnsupportedOperationException("Completar");
    }

    public Optional<NodoArbol<T>> buscar(Predicate<? super T> predicado) {
        throw new UnsupportedOperationException("Completar");
    }
}
