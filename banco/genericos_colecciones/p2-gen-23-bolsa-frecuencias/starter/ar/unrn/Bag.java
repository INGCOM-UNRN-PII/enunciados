package ar.unrn;

import java.util.Iterator;
import java.util.Optional;
import java.util.Set;

public class Bag<T> implements Iterable<T> {
    public void agregar(T elemento) {
        throw new UnsupportedOperationException("Completar");
    }

    public void agregar(T elemento, int cantidad) {
        throw new UnsupportedOperationException("Completar");
    }

    public boolean quitar(T elemento) {
        throw new UnsupportedOperationException("Completar");
    }

    public int contar(T elemento) {
        throw new UnsupportedOperationException("Completar");
    }

    public Set<T> elementosUnicos() {
        throw new UnsupportedOperationException("Completar");
    }

    public Optional<T> masFrecuente() {
        throw new UnsupportedOperationException("Completar");
    }

    public int totalElementos() {
        throw new UnsupportedOperationException("Completar");
    }

    @Override
    public Iterator<T> iterator() {
        throw new UnsupportedOperationException("Completar");
    }
}
