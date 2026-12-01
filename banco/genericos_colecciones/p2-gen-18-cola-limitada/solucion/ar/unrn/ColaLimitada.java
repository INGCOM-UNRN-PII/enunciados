package ar.unrn;

import java.util.ArrayDeque;
import java.util.Collections;
import java.util.Deque;
import java.util.Iterator;

public class ColaLimitada<T> implements Iterable<T> {
    private final int capacidad;
    private final Deque<T> deque = new ArrayDeque<>();

    public ColaLimitada(int capacidad) {
        if (capacidad <= 0) {
            throw new IllegalArgumentException("La capacidad debe ser positiva");
        }
        this.capacidad = capacidad;
    }

    public boolean offer(T elemento) {
        if (elemento == null) {
            throw new IllegalArgumentException("No se admiten elementos nulos");
        }
        if (isFull()) {
            return false;
        }
        deque.addLast(elemento);
        return true;
    }

    public void add(T elemento) {
        if (!offer(elemento)) {
            throw new IllegalStateException("La cola está llena");
        }
    }

    public T poll() {
        return deque.pollFirst();
    }

    public T peek() {
        return deque.peekFirst();
    }

    public boolean isEmpty() {
        return deque.isEmpty();
    }

    public boolean isFull() {
        return deque.size() >= capacidad;
    }

    public int size() {
        return deque.size();
    }

    public int capacidad() {
        return capacidad;
    }

    @Override
    public Iterator<T> iterator() {
        return Collections.unmodifiableCollection(deque).iterator();
    }
}
