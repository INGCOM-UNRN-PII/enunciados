package ar.unrn;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.NoSuchElementException;

public class ColaConDosPilas<T> {
    private final Deque<T> entrada = new ArrayDeque<>();
    private final Deque<T> salida = new ArrayDeque<>();

    public void encolar(T elemento) {
        throw new UnsupportedOperationException("Completar");
    }

    public T desencolar() {
        throw new UnsupportedOperationException("Completar");
    }

    public T frente() {
        throw new UnsupportedOperationException("Completar");
    }

    public boolean estaVacia() {
        throw new UnsupportedOperationException("Completar");
    }

    public int tamanio() {
        throw new UnsupportedOperationException("Completar");
    }
}
